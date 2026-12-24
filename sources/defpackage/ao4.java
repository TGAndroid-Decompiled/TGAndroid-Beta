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
import org.telegram.tlgen.TLMethod_chatlists_deleteExportedInvite;
import org.telegram.ui.ActionBar.e;
public abstract class ao4 extends FrameLayout implements e8c {
    public TL_chatlists.TL_exportedChatlistInvite H;
    public final e a;
    public final int b;
    public final int c;
    public final Drawable d;
    public final Drawable e;
    public final kp f;
    public final kp h;
    public final Paint n;
    public final Paint r;
    public float s;
    public boolean w;
    public ValueAnimator x;
    public String y;

    public ao4(Context context, e eVar, int i, int i2) {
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
        kp kpVar = new kp(context, true, true, false);
        this.f = kpVar;
        kpVar.setTextSize(cn.M(15.66f));
        n9c.U(kpVar, l8c.A6, null);
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        kpVar.setGravity(i3);
        kpVar.setEllipsizeByGradient(true);
        boolean z = xo6.a0;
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
        addView(kpVar, mgf.d(-1, 20.0f, 55, f, 10.33f, f2, 0.0f));
        kp kpVar2 = new kp(context, false, false, false);
        this.h = kpVar2;
        kpVar2.setTextSize(cn.M(13.0f));
        n9c.U(kpVar2, l8c.t6, null);
        if (xo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        kpVar2.setGravity(i4);
        boolean z2 = xo6.a0;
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
        addView(kpVar2, mgf.d(-1, 16.0f, 55, f3, 33.33f, f4, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(getContext().getResources().getDrawable(2131231253));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = l8c.c6;
        l4a d0 = l8c.d0(l8c.v0(null, i5, false), 1, -1);
        j9c M = n9c.M(i5);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, null);
        int i6 = l8c.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView, i6, null, mode);
        imageView.setOnClickListener(new xk3(this, (byte) 16));
        imageView.setContentDescription(xo6.M0(2131754834, null));
        boolean z3 = xo6.a0;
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
        addView(imageView, mgf.d(40, 40.0f, i7, f5, 4.0f, f6, 4.0f));
        Paint paint = new Paint();
        this.n = paint;
        paint.setColor(l8c.v0(null, l8c.xi, false));
        Paint paint2 = new Paint();
        this.r = paint2;
        paint2.setColor(l8c.v0(null, l8c.fk, false));
        Drawable mutate = getContext().getResources().getDrawable(2131232220).mutate();
        this.d = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131232221).mutate();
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
        TLMethod_chatlists_deleteExportedInvite tLMethod_chatlists_deleteExportedInvite = new TLMethod_chatlists_deleteExportedInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tLMethod_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = this.c;
        tLMethod_chatlists_deleteExportedInvite.slug = substring;
        zn4 zn4Var = new zn4(this, (byte) 2);
        ConnectionsManager.getInstance(this.b).sendRequest(tLMethod_chatlists_deleteExportedInvite, new q34(this, zn4Var, (byte) 4));
        cn.h3(zn4Var, 150L);
    }

    public abstract void b(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite);

    public void c() {
        e eVar = this.a;
        if (!(eVar instanceof go4)) {
            return;
        }
        ew ewVar = ((go4) eVar).a;
        g76 K = g76.K(eVar, this);
        K.Z(ewVar.c1(this, false));
        K.b(2131232335, xo6.M0(2131750353, null), new zn4(this, (byte) 0), false);
        K.b(2131232123, xo6.M0(2131751457, null), new zn4(this, (byte) 1), true);
        if (xo6.a0) {
            K.i = (byte) 3;
        }
        K.c0();
    }

    public final void d() {
        if (this.y == null) {
            return;
        }
        cg9 cg9Var = new cg9(getContext(), xo6.M0(2131748809, null), this.y, xo6.M0(2131746067, null), false);
        cg9Var.z0();
        cg9Var.show();
    }

    public final void e(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite, boolean z) {
        boolean z2;
        if (this.H == tL_exportedChatlistInvite) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.H = tL_exportedChatlistInvite;
        String str = tL_exportedChatlistInvite.url;
        this.y = str;
        if (str.startsWith("http://")) {
            str = str.substring(7);
        }
        if (str.startsWith("https://")) {
            str = str.substring(8);
        }
        boolean isEmpty = TextUtils.isEmpty(tL_exportedChatlistInvite.title);
        kp kpVar = this.f;
        if (isEmpty) {
            kpVar.c(str, z2, true);
        } else {
            kpVar.c(tL_exportedChatlistInvite.title, z2, true);
        }
        this.h.c(xo6.G(tL_exportedChatlistInvite.peers.size(), "FilterInviteChats", new Object[0]), z2, true);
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
                ofFloat.addUpdateListener(new nh4(this, (byte) 5));
                this.x.addListener(new a8((byte) 29, this, z3));
                this.x.setInterpolator(m93.h);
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
        if (xo6.a0) {
            M = getMeasuredWidth() - cn.M(32.0f);
        } else {
            M = cn.M(32.0f);
        }
        float f = M;
        canvas.drawCircle(f, getMeasuredHeight() / 2.0f, cn.M(16.0f), this.n);
        float f2 = 0.0f;
        if (this.s > 0.0f) {
            canvas.drawCircle(f, getMeasuredHeight() / 2.0f, cn.M(16.0f) * this.s, this.r);
        }
        float f3 = this.s;
        if (f3 < 1.0f) {
            Drawable drawable = this.d;
            drawable.setAlpha((int) ((1.0f - f3) * 255.0f));
            drawable.setBounds(M - cn.M(14.0f), (getMeasuredHeight() / 2) - cn.M(14.0f), cn.M(14.0f) + M, cn.M(14.0f) + (getMeasuredHeight() / 2));
            drawable.draw(canvas);
        }
        float f4 = this.s;
        if (f4 > 0.0f) {
            Drawable drawable2 = this.e;
            drawable2.setAlpha((int) (f4 * 255.0f));
            drawable2.setBounds(M - cn.M(14.0f), (getMeasuredHeight() / 2) - cn.M(14.0f), cn.M(14.0f) + M, cn.M(14.0f) + (getMeasuredHeight() / 2));
            drawable2.draw(canvas);
        }
        if (this.w) {
            if (!xo6.a0) {
                f2 = cn.M(64.0f);
            }
            float f5 = f2;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
                i = cn.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f5, measuredHeight, measuredWidth - i, getMeasuredHeight(), l8c.h0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.H;
        String str2 = "";
        if (tL_exportedChatlistInvite == null || TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
            str = "";
        } else {
            str = y50.k(new StringBuilder(), this.H.title, "\n ");
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(xo6.M0(2131748788, null));
        sb.append(", ");
        sb.append((Object) this.h.getText());
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite2 = this.H;
        if (tL_exportedChatlistInvite2 != null && TextUtils.isEmpty(tL_exportedChatlistInvite2.title)) {
            str2 = "\n\n" + this.H.url;
        }
        sb.append(str2);
        accessibilityNodeInfo.setContentDescription(sb.toString());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(60.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(l8c.v0(null, l8c.xi, false));
            this.r.setColor(l8c.v0(null, l8c.fk, false));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
