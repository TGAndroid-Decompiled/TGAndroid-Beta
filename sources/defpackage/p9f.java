package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
public final class p9f extends FrameLayout implements rle {
    public final ule a;
    public final cg0 b;
    public final eh0 c;
    public final bwa d;
    public final ImageView e;
    public final sd0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public p9f(Context context, ule uleVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        float f5;
        float f6;
        float f7;
        float f8;
        this.r = t9f.w0;
        this.x = true;
        this.a = uleVar;
        this.s = yle.u0(yle.s6, uleVar);
        this.w = yle.u0(yle.h6, uleVar);
        this.f = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(24.0f));
        boolean z = fj6.a0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i6 = i | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 11.0f;
        }
        if (z) {
            f2 = 11.0f;
        } else {
            f2 = 0.0f;
        }
        addView(cg0Var, euh.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        eh0 eh0Var = new eh0(context, (byte) 6);
        this.c = eh0Var;
        ex7.i(eh0Var);
        ane.W(eh0Var, yle.A6, uleVar);
        eh0Var.setTextSize(17);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        eh0Var.setGravity(i2 | 48);
        boolean z2 = fj6.a0;
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i7 = i3 | 48;
        if (z2) {
            f3 = 28.0f;
        } else {
            f3 = 72.0f;
        }
        if (z2) {
            f4 = 72.0f;
        } else {
            f4 = 28.0f;
        }
        addView(eh0Var, euh.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        bwa bwaVar = new bwa(context);
        this.d = bwaVar;
        bwaVar.setTextSize(14);
        if (fj6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        bwaVar.setGravity(i4 | 48);
        boolean z3 = fj6.a0;
        if (z3) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i8 = i5 | 48;
        if (z3) {
            f5 = 28.0f;
        } else {
            f5 = 72.0f;
        }
        if (z3) {
            f6 = 72.0f;
        } else {
            f6 = 28.0f;
        }
        addView(bwaVar, euh.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(imageView, yle.g6, uleVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = fj6.a0;
        int i9 = (z4 ? 5 : 3) | 16;
        if (z4) {
            f7 = 0.0f;
        } else {
            f7 = 16.0f;
        }
        if (z4) {
            f8 = 16.0f;
        } else {
            f8 = 0.0f;
        }
        addView(imageView, euh.d(-2, -2.0f, i9, f7, 0.0f, f8, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        bxb bxbVar;
        k2d k2dVar;
        String str2;
        h3d h3dVar;
        float f;
        cg0 cg0Var = this.b;
        bwa bwaVar = this.d;
        eh0 eh0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            eh0Var.k("");
            bwaVar.l("", false);
            cg0Var.setImageDrawable(null);
            return;
        }
        this.h = str;
        if (tLObject instanceof k2d) {
            k2dVar = (k2d) tLObject;
            bxbVar = null;
        } else if (tLObject instanceof bxb) {
            bxbVar = (bxb) tLObject;
            k2dVar = null;
        } else {
            bxbVar = null;
            k2dVar = null;
        }
        sd0 sd0Var = this.f;
        if (k2dVar != null) {
            sd0Var.p(k2dVar);
        } else if (bxbVar != null) {
            sd0Var.o(bxbVar);
        } else {
            sd0Var.j(this.n, "#", null, null);
        }
        if (k2dVar != null) {
            str2 = faf.r(k2dVar);
        } else {
            str2 = bxbVar.title;
        }
        eh0Var.k(str2);
        if (this.h != null) {
            bwaVar.setTextColor(this.s);
            bwaVar.l(this.h, false);
            if (cg0Var != null) {
                cg0Var.g(k2dVar, sd0Var);
            }
        } else if (k2dVar != null) {
            if (k2dVar.bot) {
                bwaVar.setTextColor(this.s);
                if (k2dVar.bot_chat_history) {
                    bwaVar.l(fj6.M0(2131752889, null), false);
                } else {
                    bwaVar.l(fj6.M0(2131752890, null), false);
                }
            } else {
                long j = k2dVar.id;
                int i = this.r;
                if (j != t9f.h(i).e() && (((h3dVar = k2dVar.status) == null || h3dVar.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !mk7.w1(i).f0.containsKey(Long.valueOf(k2dVar.id)))) {
                    bwaVar.setTextColor(this.s);
                    bwaVar.l(fj6.d0(i, k2dVar, null, null), false);
                } else {
                    bwaVar.setTextColor(this.w);
                    bwaVar.l(fj6.M0(2131747358, null), false);
                }
            }
            cg0Var.g(k2dVar, sd0Var);
        } else if (bxbVar != null) {
            bwaVar.setTextColor(this.s);
            if (qe2.T(bxbVar) && !bxbVar.megagroup) {
                int i2 = bxbVar.participants_count;
                if (i2 != 0) {
                    bwaVar.l(fj6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!qe2.t0(bxbVar)) {
                    bwaVar.l(fj6.M0(2131752258, null), false);
                } else {
                    bwaVar.l(fj6.M0(2131752247, null), false);
                }
            } else {
                int i3 = bxbVar.participants_count;
                if (i3 != 0) {
                    bwaVar.l(fj6.G(i3, "Members", new Object[0]), false);
                } else if (bxbVar.has_geo) {
                    bwaVar.l(fj6.M0(2131748248, null), false);
                } else if (!qe2.t0(bxbVar)) {
                    bwaVar.l(fj6.M0(2131748247, null), false);
                } else {
                    bwaVar.l(fj6.M0(2131748244, null), false);
                }
            }
            cg0Var.g(bxbVar, sd0Var);
        } else {
            cg0Var.setImageDrawable(sd0Var);
        }
        if (bxbVar != null && bxbVar.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        cg0Var.setRoundRadius(nm.M(f));
        ImageView imageView = this.e;
        if (imageView.getVisibility() == 0) {
            imageView.setVisibility(8);
            imageView.setImageResource(0);
            return;
        }
        imageView.getVisibility();
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(70.0f), 1073741824));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            ule uleVar = this.a;
            if (this.x) {
                this.s = yle.u0(yle.s6, uleVar);
                this.w = yle.u0(yle.h6, uleVar);
            }
            bwa bwaVar = this.d;
            if (bwaVar != null) {
                int textColor = bwaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    bwaVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    bwaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
