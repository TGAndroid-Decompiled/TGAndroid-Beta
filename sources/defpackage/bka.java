package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SessionsActivity;
public final class bka extends FrameLayout implements oxb, kv7 {
    public final mf0 a;
    public final ny0 b;
    public final tf1 c;
    public int d;
    public int e;
    public final SessionsActivity f;

    public bka(SessionsActivity sessionsActivity, Context context) {
        super(context);
        this.f = sessionsActivity;
        tf1 tf1Var = new tf1();
        this.c = tf1Var;
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, x2f.d(120, 120.0f, 1, 0.0f, 16.0f, 0.0f, 0.0f));
        tf1Var.j = false;
        tf1Var.n = 1.2f;
        mf0Var.setOnClickListener(new h6(this, (byte) 14));
        int i = vxb.A6;
        vxb.v0(null, i, false);
        int i2 = vxb.X5;
        vxb.v0(null, i2, false);
        int i3 = vxb.xi;
        vxb.v0(null, i3, false);
        vxb.v0(null, i2, false);
        dd6 dd6Var = new dd6(context, null);
        addView(dd6Var, x2f.d(-1, -2.0f, 0, 36.0f, 152.0f, 36.0f, 0.0f));
        dd6Var.setGravity(1);
        xyb.X(dd6Var, i, null);
        dd6Var.setTextSize(1, 15.0f);
        xyb.G(dd6Var, vxb.D6, null);
        xyb.C(dd6Var, vxb.E6, null);
        String M0 = fi6.M0(2131753875, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int i4 = indexOf + 1;
        int indexOf2 = M0.indexOf(42, i4);
        if (indexOf != -1 && indexOf2 != -1 && indexOf != indexOf2) {
            dd6Var.setMovementMethod(new xl((byte) 0));
            spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, i4, (CharSequence) "");
            spannableStringBuilder.setSpan(new dic(fi6.M0(2131753879, null), (owb) null), indexOf, indexOf2 - 1, 33);
        }
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf(42);
        int i5 = indexOf3 + 1;
        int indexOf4 = spannableStringBuilder2.indexOf(42, i5);
        if (indexOf3 != -1 && indexOf4 != -1 && indexOf3 != indexOf4) {
            dd6Var.setMovementMethod(new xl((byte) 0));
            spannableStringBuilder.replace(indexOf4, indexOf4 + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf3, i5, (CharSequence) "");
            spannableStringBuilder.setSpan(new dic(fi6.M0(2131753869, null), (owb) null), indexOf3, indexOf4 - 1, 33);
        }
        dd6Var.setText(spannableStringBuilder);
        ny0 ny0Var = new ny0((byte) 6, context, this);
        this.b = ny0Var;
        ny0Var.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        ny0Var.setGravity(17);
        ny0Var.setTextSize(1, 14.0f);
        ny0Var.setTypeface(bm.o());
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) ".  ").append((CharSequence) fi6.M0(2131748635, null));
        spannableStringBuilder3.setSpan(new ip2(0, getContext().getDrawable(2131232256)), 0, 1, 0);
        ny0Var.setText(spannableStringBuilder3);
        xyb.X(ny0Var, vxb.Bi, null);
        int M = bm.M(24.0f);
        int v0 = vxb.v0(null, i3, false);
        int v02 = vxb.v0(null, vxb.zi, false);
        ny0Var.setBackground(vxb.g0(M, M, M, M, v0, v02, v02));
        ny0Var.setOnClickListener(new mu8(this, (byte) 27));
        addView(ny0Var, x2f.d(-1, 48.0f, 80, 16.0f, 15.0f, 16.0f, 16.0f));
        a();
    }

    public final void a() {
        int i;
        TLRPC.Document document;
        int i2;
        boolean z;
        int i3;
        SessionsActivity sessionsActivity = this.f;
        i = ((e) sessionsActivity).currentAccount;
        TLRPC.TL_messages_stickerSet q0 = my6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            i3 = ((e) sessionsActivity).currentAccount;
            q0 = my6.d0(i3).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        aqb aqbVar = null;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() > 6) {
            document = tL_messages_stickerSet.documents.get(6);
        } else {
            document = null;
        }
        if (document != null) {
            aqbVar = is3.d(document.thumbs, vxb.W6, 0.2f, false);
        }
        aqb aqbVar2 = aqbVar;
        if (aqbVar2 != null) {
            aqbVar2.e = 512;
            aqbVar2.f = 512;
        }
        if (document == null) {
            i2 = ((e) sessionsActivity).currentAccount;
            my6 d0 = my6.d0(i2);
            if (tL_messages_stickerSet == null) {
                z = true;
            } else {
                z = false;
            }
            d0.e1("tg_placeholders_android", false, z);
            return;
        }
        qt5 b = qt5.b(document);
        mf0 mf0Var = this.a;
        mf0Var.o(b, "130_130", "tgs", aqbVar2, tL_messages_stickerSet);
        mf0Var.getImageReceiver().M(2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        a();
        i = ((e) this.f).currentAccount;
        ov7.f(i).b(this, ov7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        super.onDetachedFromWindow();
        i = ((e) this.f).currentAccount;
        ov7.f(i).n(this, ov7.A0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(276.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = vxb.v0(null, vxb.xi, false);
            int v02 = vxb.v0(null, vxb.zi, false);
            ny0 ny0Var = this.b;
            if (ny0Var != null && (v0 != this.d || v02 != this.e)) {
                this.d = v0;
                this.e = v02;
                int M = bm.M(24.0f);
                ny0Var.setBackground(vxb.g0(M, M, M, M, v0, v02, v02));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
