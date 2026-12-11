package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nb7 extends FrameLayout implements bwb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final rd0 d;
    public final kua e;
    public final int f;
    public final boolean h;
    public final ao4 n;
    public boolean r;
    public zwb s;
    public int w;

    public nb7(Context context, int i, ca7 ca7Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!ca7Var.h4() && !ca7.R4(ca7Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        ao4 ao4Var = new ao4(context, null);
        this.n = ao4Var;
        ao4Var.e(jwb.G8, jwb.i6, -1);
        ao4Var.setViewType(13);
        ao4Var.setIsSingleCell(false);
        addView(ao4Var, b1f.c(-1.0f, -2));
        kua kuaVar = new kua(context);
        this.e = kuaVar;
        kuaVar.setTextSize(16);
        kuaVar.setEllipsizeByGradient(true);
        kuaVar.setRightPadding(am.M(62.0f));
        addView(kuaVar, b1f.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        rd0 rd0Var = new rd0(context, false);
        this.d = rd0Var;
        rd0Var.setStyle(11);
        rd0Var.setAvatarsTextSize(am.M(22.0f));
        addView(rd0Var, b1f.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        hxb.W(kuaVar, jwb.E8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = ca7Var.f1();
        tL_messages_getMessageReadParticipants.peer = li7.s1(i).j1(ca7.B0(ca7Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, b1f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232308;
        } else {
            i2 = 2131232366;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        hxb.x(this, mutate, jwb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        rd0Var.setAlpha(0.0f);
        kuaVar.setAlpha(0.0f);
        TLRPC.Peer peer = ca7Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new zg(this, j, i, chat));
        int x0 = jwb.x0(null, jwb.I5, false);
        this.w = x0;
        setBackground(jwb.Y(x0, 6, 0));
        setEnabled(false);
    }

    public final ye9 a() {
        zwb zwbVar = this.s;
        if (zwbVar != null) {
            return zwbVar;
        }
        zwb zwbVar2 = new zwb(getContext(), null, (byte) 9);
        this.s = zwbVar2;
        getContext();
        zwbVar2.setLayoutManager(new pa6());
        this.s.i(new js(this, (byte) 6));
        this.s.setAdapter(new wy0(this, (byte) 5));
        return this.s;
    }

    public final void b() {
        boolean z;
        rd0 rd0Var;
        String str;
        ArrayList arrayList = this.c;
        if (arrayList.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        setEnabled(z);
        int i = 0;
        while (true) {
            rd0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                rd0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                rd0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            rd0Var.setTranslationX(am.M(24.0f));
        } else if (arrayList.size() == 2) {
            rd0Var.setTranslationX(am.M(12.0f));
        } else {
            rd0Var.setTranslationX(0.0f);
        }
        int M = am.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        kua kuaVar = this.e;
        kuaVar.setRightPadding(M);
        rd0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            kuaVar.l(px2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            kuaVar.l(jh6.M0(2131747786, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            kuaVar.l(jh6.G(arrayList2.size(), str, new Object[0]), false);
        }
        kuaVar.animate().alpha(1.0f).setDuration(220L).start();
        rd0Var.animate().alpha(1.0f).setDuration(220L).start();
        ao4 ao4Var = this.n;
        ao4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ri4(ao4Var)).start();
        zwb zwbVar = this.s;
        if (zwbVar != null) {
            zwbVar.getAdapter();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        boolean z = true;
        this.r = true;
        ao4 ao4Var = this.n;
        if (ao4Var.getVisibility() != 0) {
            z = false;
        }
        kua kuaVar = this.e;
        kuaVar.setVisibility(8);
        if (z) {
            ao4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            ao4Var.getLayoutParams().width = getMeasuredWidth();
            ao4Var.setVisibility(0);
        }
        kuaVar.setVisibility(0);
        kuaVar.getLayoutParams().width = getMeasuredWidth() - am.M(40.0f);
        this.r = false;
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.r) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void updateColors() {
        try {
            int x0 = jwb.x0(null, jwb.I5, false);
            if (getBackground() != null && x0 != this.w) {
                this.w = x0;
                jwb.H1(getBackground(), x0, true);
            }
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
