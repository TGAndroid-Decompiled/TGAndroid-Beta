package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public abstract class gj4 extends FrameLayout implements vxb {
    public TL_chatlists.TL_exportedChatlistInvite E;
    public final e a;
    public final int b;
    public final int c;
    public final Drawable d;
    public final Drawable e;
    public final jo f;
    public final jo h;
    public final Paint n;
    public final Paint r;
    public float s;
    public boolean w;
    public ValueAnimator x;
    public String y;

    public gj4(Context context, e eVar, int i, int i2) {
        super(context);
        int i3;
        float f;
        float f2;
        int i4;
        float f3;
        float f4;
        float f5;
        float f6;
        this.a = eVar;
        this.b = i;
        this.c = i2;
        setImportantForAccessibility(1);
        jo joVar = new jo(context, true, true, false);
        this.f = joVar;
        joVar.setTextSize(bm.M(15.66f));
        ezb.U(joVar, cyb.A6, null);
        if (hi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        joVar.setGravity(i3);
        joVar.setEllipsizeByGradient(true);
        boolean z = hi6.a0;
        if (z) {
            f = 56.0f;
        } else {
            f = 64.0f;
        }
        if (z) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        addView(joVar, h3f.d(-1, 20.0f, 55, f, 10.33f, f2, 0.0f));
        jo joVar2 = new jo(context, false, false, false);
        this.h = joVar2;
        joVar2.setTextSize(bm.M(13.0f));
        ezb.U(joVar2, cyb.t6, null);
        if (hi6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        joVar2.setGravity(i4);
        boolean z2 = hi6.a0;
        if (z2) {
            f3 = 56.0f;
        } else {
            f3 = 64.0f;
        }
        if (z2) {
            f4 = 64.0f;
        } else {
            f4 = 56.0f;
        }
        addView(joVar2, h3f.d(-1, 16.0f, 55, f3, 33.33f, f4, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(getContext().getResources().getDrawable(2131231250));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = cyb.c6;
        wv9 c0 = cyb.c0(cyb.v0(null, i5, false), 1, -1);
        azb M = ezb.M(i5);
        imageView.setBackground(c0);
        ezb.j(imageView, c0, null, M, null);
        int i6 = cyb.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ezb.s(imageView, i6, null, mode);
        imageView.setOnClickListener(new vh3(this, (byte) 15));
        imageView.setContentDescription(hi6.M0(2131754834, null));
        boolean z3 = hi6.a0;
        int i7 = (z3 ? 3 : 5) | 16;
        if (z3) {
            f5 = 8.0f;
        } else {
            f5 = 4.0f;
        }
        if (z3) {
            f6 = 4.0f;
        } else {
            f6 = 8.0f;
        }
        addView(imageView, h3f.d(40, 40.0f, i7, f5, 4.0f, f6, 4.0f));
        Paint paint = new Paint();
        this.n = paint;
        paint.setColor(cyb.v0(null, cyb.xi, false));
        Paint paint2 = new Paint();
        this.r = paint2;
        paint2.setColor(cyb.v0(null, cyb.fk, false));
        Drawable mutate = getContext().getResources().getDrawable(2131232215).mutate();
        this.d = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131232216).mutate();
        this.e = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        setWillNotDraw(false);
    }

    public final void a() {
        String substring;
        String str = this.y;
        if (str == null) {
            substring = null;
        } else {
            substring = str.substring(str.lastIndexOf(47) + 1);
        }
        if (substring == null) {
            return;
        }
        TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = this.c;
        tL_chatlists_deleteExportedInvite.slug = substring;
        ej4 ej4Var = new ej4(this, (byte) 2);
        ConnectionsManager.getInstance(this.b).sendRequest(tL_chatlists_deleteExportedInvite, new nz3(this, ej4Var, (byte) 3));
        bm.g3(ej4Var, 150L);
    }

    public abstract void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite);

    public void c() {
        e eVar = this.a;
        if (!(eVar instanceof mj4)) {
            return;
        }
        cv cvVar = ((mj4) eVar).a;
        s06 K = s06.K(eVar, this);
        K.Z(cvVar.b1(this, false));
        K.b(2131232330, hi6.M0(2131750423, null), new ej4(this, (byte) 0), false);
        K.b(2131232118, hi6.M0(2131751493, null), new ej4(this, (byte) 1), true);
        if (hi6.a0) {
            K.i = (byte) 3;
        }
        K.c0();
    }

    public final void d() {
        if (this.y == null) {
            return;
        }
        o79 o79Var = new o79(getContext(), hi6.M0(2131748891, null), this.y, hi6.M0(2131746148, null), false);
        o79Var.y0();
        o79Var.show();
    }

    public final void e(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite, boolean z) {
        boolean z2;
        if (this.E == tL_exportedChatlistInvite) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.E = tL_exportedChatlistInvite;
        String str = tL_exportedChatlistInvite.url;
        this.y = str;
        if (str.startsWith("http://")) {
            str = str.substring(7);
        }
        if (str.startsWith("https://")) {
            str = str.substring(8);
        }
        boolean isEmpty = TextUtils.isEmpty(tL_exportedChatlistInvite.title);
        jo joVar = this.f;
        if (isEmpty) {
            joVar.c(str, z2, true);
        } else {
            joVar.c(tL_exportedChatlistInvite.title, z2, true);
        }
        this.h.c(hi6.G(tL_exportedChatlistInvite.peers.size(), "FilterInviteChats", new Object[0]), z2, true);
        if (this.w != z) {
            this.w = z;
            invalidate();
        }
        boolean z3 = tL_exportedChatlistInvite.revoked;
        if ((z3 ? 1.0f : 0.0f) != this.s) {
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.x = null;
            }
            float f = 0.0f;
            if (z2) {
                float f2 = this.s;
                if (z3) {
                    f = 1.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new md4(this, (byte) 3));
                this.x.addListener(new fj4((byte) 0, this, z3));
                this.x.setInterpolator(f73.h);
                this.x.setDuration(350L);
                this.x.start();
                return;
            }
            if (z3) {
                f = 1.0f;
            }
            this.s = f;
            invalidate();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        int i;
        super.onDraw(canvas);
        if (hi6.a0) {
            M = getMeasuredWidth() - bm.M(32.0f);
        } else {
            M = bm.M(32.0f);
        }
        float f = M;
        canvas.drawCircle(f, getMeasuredHeight() / 2.0f, bm.M(16.0f), this.n);
        float f2 = 0.0f;
        if (this.s > 0.0f) {
            canvas.drawCircle(f, getMeasuredHeight() / 2.0f, bm.M(16.0f) * this.s, this.r);
        }
        float f3 = this.s;
        if (f3 < 1.0f) {
            Drawable drawable = this.d;
            drawable.setAlpha((int) ((1.0f - f3) * 255.0f));
            drawable.setBounds(M - bm.M(14.0f), (getMeasuredHeight() / 2) - bm.M(14.0f), bm.M(14.0f) + M, bm.M(14.0f) + (getMeasuredHeight() / 2));
            drawable.draw(canvas);
        }
        float f4 = this.s;
        if (f4 > 0.0f) {
            Drawable drawable2 = this.e;
            drawable2.setAlpha((int) (f4 * 255.0f));
            drawable2.setBounds(M - bm.M(14.0f), (getMeasuredHeight() / 2) - bm.M(14.0f), bm.M(14.0f) + M, bm.M(14.0f) + (getMeasuredHeight() / 2));
            drawable2.draw(canvas);
        }
        if (this.w) {
            if (!hi6.a0) {
                f2 = bm.M(64.0f);
            }
            float f5 = f2;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (hi6.a0) {
                i = bm.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f5, measuredHeight, measuredWidth - i, getMeasuredHeight(), cyb.h0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.E;
        String str2 = "";
        if (tL_exportedChatlistInvite == null || TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
            str = "";
        } else {
            str = o40.l(new StringBuilder(), this.E.title, "\n ");
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(hi6.M0(2131748870, null));
        sb.append(", ");
        sb.append((Object) this.h.getText());
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2 = this.E;
        if (tL_exportedChatlistInvite2 != null && TextUtils.isEmpty(tL_exportedChatlistInvite2.title)) {
            str2 = "\n\n" + this.E.url;
        }
        sb.append(str2);
        accessibilityNodeInfo.setContentDescription(sb.toString());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(cyb.v0(null, cyb.xi, false));
            this.r.setColor(cyb.v0(null, cyb.fk, false));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
