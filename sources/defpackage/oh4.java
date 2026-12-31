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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class oh4 extends FrameLayout implements tue {
    public oxb H;
    public final byte I;
    public final oa J;
    public final e a;
    public final int b;
    public final int c;
    public final Drawable d;
    public final Drawable e;
    public final xo f;
    public final xo h;
    public final Paint n;
    public final Paint r;
    public float s;
    public boolean w;
    public ValueAnimator x;
    public String y;

    public oh4(Context context, e eVar, int i, int i2) {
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
        xo xoVar = new xo(context, true, true, false);
        this.f = xoVar;
        xoVar.setTextSize(pm.M(15.66f));
        bwe.U(xoVar, ave.A6, null);
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        xoVar.setGravity(i3);
        xoVar.setEllipsizeByGradient(true);
        boolean z = rf6.a0;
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
        addView(xoVar, g2i.d(-1, 20.0f, 55, f, 10.33f, f2, 0.0f));
        xo xoVar2 = new xo(context, false, false, false);
        this.h = xoVar2;
        xoVar2.setTextSize(pm.M(13.0f));
        bwe.U(xoVar2, ave.t6, null);
        if (rf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        xoVar2.setGravity(i4);
        boolean z2 = rf6.a0;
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
        addView(xoVar2, g2i.d(-1, 16.0f, 55, f3, 33.33f, f4, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(getContext().getResources().getDrawable(2131231253));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = ave.c6;
        rq9 d0 = ave.d0(ave.v0(null, i5, false), 1, -1);
        xve M = bwe.M(i5);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, null);
        int i6 = ave.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView, i6, null, mode);
        imageView.setOnClickListener(new dg3(this, (byte) 16));
        imageView.setContentDescription(rf6.M0(2131754834, null));
        boolean z3 = rf6.a0;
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
        addView(imageView, g2i.d(40, 40.0f, i7, f5, 4.0f, f6, 4.0f));
        Paint paint = new Paint();
        this.n = paint;
        paint.setColor(ave.v0(null, ave.xi, false));
        Paint paint2 = new Paint();
        this.r = paint2;
        paint2.setColor(ave.v0(null, ave.fk, false));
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
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLMethod.chatlist = tLObject;
        tLObject.filter_id = this.c;
        tLMethod.slug = substring;
        uh4 uh4Var = new uh4(this, (byte) 2);
        ConnectionsManager.getInstance(this.b).sendRequest(tLMethod, new sy3(this, uh4Var, (byte) 4));
        pm.i3(uh4Var, 150L);
    }

    public final void b() {
        if (this.y == null) {
            return;
        }
        j39 j39Var = new j39(getContext(), rf6.M0(2131748812, null), this.y, rf6.M0(2131746037, null), false);
        j39Var.y0();
        j39Var.show();
    }

    public final void c(oxb oxbVar, boolean z) {
        boolean z2;
        if (this.H == oxbVar) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.H = oxbVar;
        String str = oxbVar.url;
        this.y = str;
        if (str.startsWith("http://")) {
            str = str.substring(7);
        }
        if (str.startsWith("https://")) {
            str = str.substring(8);
        }
        boolean isEmpty = TextUtils.isEmpty(oxbVar.title);
        xo xoVar = this.f;
        if (isEmpty) {
            xoVar.c(str, z2, true);
        } else {
            xoVar.c(oxbVar.title, z2, true);
        }
        this.h.c(rf6.G(oxbVar.peers.size(), "FilterInviteChats", new Object[0]), z2, true);
        if (this.w != z) {
            this.w = z;
            invalidate();
        }
        boolean z3 = oxbVar.revoked;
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
                ofFloat.addUpdateListener(new nb4(this, (byte) 5));
                this.x.addListener(new a8(this, z3, (byte) 29));
                this.x.setInterpolator(t43.h);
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
        if (rf6.a0) {
            M = getMeasuredWidth() - pm.M(32.0f);
        } else {
            M = pm.M(32.0f);
        }
        float f = M;
        canvas.drawCircle(f, getMeasuredHeight() / 2.0f, pm.M(16.0f), this.n);
        float f2 = 0.0f;
        if (this.s > 0.0f) {
            canvas.drawCircle(f, getMeasuredHeight() / 2.0f, pm.M(16.0f) * this.s, this.r);
        }
        float f3 = this.s;
        if (f3 < 1.0f) {
            Drawable drawable = this.d;
            drawable.setAlpha((int) ((1.0f - f3) * 255.0f));
            drawable.setBounds(M - pm.M(14.0f), (getMeasuredHeight() / 2) - pm.M(14.0f), pm.M(14.0f) + M, pm.M(14.0f) + (getMeasuredHeight() / 2));
            drawable.draw(canvas);
        }
        float f4 = this.s;
        if (f4 > 0.0f) {
            Drawable drawable2 = this.e;
            drawable2.setAlpha((int) (f4 * 255.0f));
            drawable2.setBounds(M - pm.M(14.0f), (getMeasuredHeight() / 2) - pm.M(14.0f), pm.M(14.0f) + M, pm.M(14.0f) + (getMeasuredHeight() / 2));
            drawable2.draw(canvas);
        }
        if (this.w) {
            if (!rf6.a0) {
                f2 = pm.M(64.0f);
            }
            float f5 = f2;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(64.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f5, measuredHeight, measuredWidth - i, getMeasuredHeight(), ave.h0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        oxb oxbVar = this.H;
        String str2 = "";
        if (oxbVar == null || TextUtils.isEmpty(oxbVar.title)) {
            str = "";
        } else {
            str = c50.k(new StringBuilder(), this.H.title, "\n ");
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(rf6.M0(2131748791, null));
        sb.append(", ");
        sb.append((Object) this.h.getText());
        oxb oxbVar2 = this.H;
        if (oxbVar2 != null && TextUtils.isEmpty(oxbVar2.title)) {
            str2 = "\n\n" + this.H.url;
        }
        sb.append(str2);
        accessibilityNodeInfo.setContentDescription(sb.toString());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(60.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(ave.v0(null, ave.xi, false));
            this.r.setColor(ave.v0(null, ave.fk, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public oh4(f81 f81Var, Context context, e eVar, int i, int i2) {
        this(context, eVar, i, i2);
        this.I = (byte) 1;
        this.J = f81Var;
    }

    public oh4(i93 i93Var, Context context, int i, int i2) {
        this(context, (e) null, i, i2);
        this.I = (byte) 0;
        this.J = i93Var;
    }
}
