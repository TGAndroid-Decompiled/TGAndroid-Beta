package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class neb extends bi9 implements h0c {
    public static final leb F3 = new k81();
    public static final meb G3 = new k81();
    public final gn A3;
    public final RectF B3;
    public final RectF C3;
    public final RectF D3;
    public boolean E3;
    public float f3;
    public keb[] g3;
    public final feb h3;
    public final gn i3;
    public Drawable j3;
    public Drawable k3;
    public Paint l3;
    public final Paint m3;
    public int n3;
    public int o3;
    public cqc p3;
    public cqc q3;
    public boolean r3;
    public boolean s3;
    public g19 t3;
    public int u3;
    public cqc v3;
    public float w3;
    public ValueAnimator x3;
    public boolean y3;
    public final gn z3;

    public neb(int i, k0c k0cVar, Context context) {
        super(context, k0cVar);
        this.f3 = 6.5f;
        this.g3 = null;
        a73 a73Var = a73.h;
        this.i3 = new gn(360L, this, a73Var);
        Paint paint = new Paint(1);
        this.m3 = paint;
        this.u3 = -1;
        this.w3 = 0.0f;
        this.y3 = true;
        this.z3 = new gn(350L, this, a73Var);
        this.A3 = new gn(350L, this, a73Var);
        this.B3 = new RectF();
        this.C3 = new RectF();
        this.D3 = new RectF();
        setPadding(0, 0, bm.M(2.0f), 0);
        feb febVar = new feb(this);
        this.h3 = febVar;
        setAdapter(febVar);
        cc6 cc6Var = new cc6();
        setLayoutManager(cc6Var);
        cc6Var.i1(0);
        setSelectorRadius(bm.M(15.0f));
        setSelectorType(1);
        int i2 = p0c.c6;
        r1c.l(this, 20, i2, k0cVar);
        paint.setColor(p0c.u0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new fe9(this, (byte) 17));
        long currentTimeMillis = System.currentTimeMillis();
        F3.c(znc.t0, Integer.valueOf(i), new c24(this, currentTimeMillis, (byte) 1));
    }

    public static void H1(neb nebVar, float f) {
        nebVar.setCategoriesShownT(f);
    }

    public static void I1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - bm.M(1.0f);
        if (view instanceof jeb) {
            jeb jebVar = (jeb) view;
            f = ho4.z(1.0f, jebVar.F, 0.15f, 0.85f) * jebVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof jeb) {
            return Math.max(0, getHeight() * (RecyclerView.U(childAt) - 1)) + this.n3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.w3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jeb) {
                float s = bm.s(f, (getChildCount() - 1) - RecyclerView.U(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((jeb) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean J1() {
        return nf6.e(8200);
    }

    public final void K1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        keb[] kebVarArr;
        this.g3 = new keb[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            kebVarArr = this.g3;
            if (i >= size) {
                break;
            }
            TLRPC.EmojiGroup emojiGroup = tL_messages_emojiGroups.groups.get(i);
            ?? obj = new Object();
            obj.c = emojiGroup.icon_emoji_id;
            if (emojiGroup instanceof TLRPC.TL_emojiGroupPremium) {
                obj.a = "premium";
            } else {
                obj.a = TextUtils.concat((CharSequence[]) emojiGroup.emoticons.toArray(new String[0])).toString();
            }
            obj.b = emojiGroup instanceof TLRPC.TL_emojiGroupGreeting;
            obj.d = emojiGroup.title;
            kebVarArr[i] = obj;
            i++;
        }
        this.g3 = M1(kebVarArr);
        this.h3.f();
        setCategoriesShownT(0.0f);
        boolean z2 = this.y3;
        if (System.currentTimeMillis() - j > 16) {
            z = true;
        }
        R1(z2, z);
    }

    public final void L1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void N1() {
        int M = (bm.M(34.0f) * this.u3) + ((-getScrollToStartWidth()) - Math.max(0, this.o3));
        scrollBy(M, 0);
        post(new mcb((tz3) this, M));
    }

    public final void O1() {
        C0(-getScrollToStartWidth(), 0, a73.h);
    }

    public void P1(int i) {
        boolean z;
        if (this.u3 < 0 && i >= 0) {
            this.A3.f(true, i);
        }
        this.u3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof jeb) {
                int U = RecyclerView.U(childAt);
                jeb jebVar = (jeb) childAt;
                if (this.u3 == U - 1) {
                    z = true;
                } else {
                    z = false;
                }
                jebVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void Q1(keb kebVar) {
        int i;
        if (this.g3 != null) {
            i = 0;
            while (true) {
                keb[] kebVarArr = this.g3;
                if (i >= kebVarArr.length) {
                    break;
                } else if (kebVarArr[i] == kebVar) {
                    break;
                } else {
                    i++;
                }
            }
            P1(i);
        }
        i = -1;
        P1(i);
    }

    public final void R1(boolean z, boolean z2) {
        int length;
        this.y3 = z;
        ?? r5 = z;
        if (this.g3 == null) {
            r5 = 0;
        }
        if (this.w3 == ((float) r5)) {
            return;
        }
        ValueAnimator valueAnimator = this.x3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.x3 = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.w3;
            if (r5 != 0) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.x3 = ofFloat;
            ofFloat.addUpdateListener(new bca(this, (byte) 21));
            this.x3.addListener(new eeb(this, (byte) 0));
            this.x3.setInterpolator(a73.h);
            ValueAnimator valueAnimator2 = this.x3;
            keb[] kebVarArr = this.g3;
            if (kebVarArr == null) {
                length = 5;
            } else {
                length = kebVarArr.length;
            }
            valueAnimator2.setDuration(length * 120);
            this.x3.start();
            return;
        }
        if (r5 != 0) {
            f = 1.0f;
        }
        setCategoriesShownT(f);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View H = H(motionEvent.getX(), motionEvent.getY());
            if (!(H instanceof jeb) || H.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.neb.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.u3;
    }

    public keb getSelectedCategory() {
        int i;
        keb[] kebVarArr = this.g3;
        if (kebVarArr != null && (i = this.u3) >= 0 && i < kebVarArr.length) {
            return kebVarArr[i];
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        R1(this.y3, false);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g19 g19Var = this.t3;
        if (g19Var != null) {
            g19Var.requestLayout();
        }
    }

    @Override
    public final void q0(int i) {
        boolean z;
        boolean z2;
        cqc cqcVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof jeb) {
                z = true;
            } else {
                if (childAt.getRight() > this.o3) {
                    z2 = false;
                }
                z = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        boolean z3 = this.r3;
        if (z3 != z2) {
            this.r3 = z2;
            cqc cqcVar2 = this.p3;
            if (cqcVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3));
                }
                cqcVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (cqcVar = this.p3) != null) {
            cqcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3))));
        }
        if (this.s3 != z) {
            this.s3 = z;
            cqc cqcVar3 = this.q3;
            if (cqcVar3 != null) {
                cqcVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override
    public void setBackgroundColor(int i) {
        Paint paint = this.l3;
        if (paint == null) {
            paint = new Paint(1);
            this.l3 = paint;
        }
        paint.setColor(i);
        Drawable mutate = getContext().getResources().getDrawable(2131231235).mutate();
        this.j3 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231234).mutate();
        this.k3 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public void setDontOccupyWidth(int i) {
        this.o3 = i;
    }

    public void setOnCategoryClick(cqc cqcVar) {
        this.v3 = cqcVar;
    }

    public void setOnScrollFully(cqc cqcVar) {
        this.q3 = cqcVar;
    }

    public void setOnScrollIntoOccupiedWidth(cqc cqcVar) {
        this.p3 = cqcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.f3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.m3.setColor(p0c.u0(p0c.c6, this.o2));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public keb[] M1(keb[] kebVarArr) {
        return kebVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
