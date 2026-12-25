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
public abstract class jlb extends un9 implements w6c {
    public static final hlb I3 = new da1();
    public static final ilb J3 = new da1();
    public ValueAnimator A3;
    public boolean B3;
    public final io C3;
    public final io D3;
    public final RectF E3;
    public final RectF F3;
    public final RectF G3;
    public boolean H3;
    public float i3;
    public glb[] j3;
    public final blb k3;
    public final io l3;
    public Drawable m3;
    public Drawable n3;
    public Paint o3;
    public final Paint p3;
    public int q3;
    public int r3;
    public cxc s3;
    public cxc t3;
    public boolean u3;
    public boolean v3;
    public a79 w3;
    public int x3;
    public cxc y3;
    public float z3;

    public jlb(int i, z6c z6cVar, Context context) {
        super(context, z6cVar);
        this.i3 = 6.5f;
        this.j3 = null;
        k93 k93Var = k93.h;
        this.l3 = new io(360L, this, k93Var);
        Paint paint = new Paint(1);
        this.p3 = paint;
        this.x3 = -1;
        this.z3 = 0.0f;
        this.B3 = true;
        this.C3 = new io(350L, this, k93Var);
        this.D3 = new io(350L, this, k93Var);
        this.E3 = new RectF();
        this.F3 = new RectF();
        this.G3 = new RectF();
        setPadding(0, 0, cn.M(2.0f), 0);
        blb blbVar = new blb(this);
        this.k3 = blbVar;
        setAdapter(blbVar);
        bi6 bi6Var = new bi6();
        setLayoutManager(bi6Var);
        bi6Var.i1(0);
        setSelectorRadius(cn.M(15.0f));
        setSelectorType(1);
        int i2 = d7c.c6;
        f8c.l(this, 20, i2, z6cVar);
        paint.setColor(d7c.u0(i2, this.r2));
        setWillNotDraw(false);
        setOnItemClickListener(new nf9(this, (byte) 18));
        long currentTimeMillis = System.currentTimeMillis();
        I3.c(yuc.w0, Integer.valueOf(i), new d64(this, currentTimeMillis, (byte) 1));
    }

    public static void I1(jlb jlbVar, float f) {
        jlbVar.setCategoriesShownT(f);
    }

    public static void J1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - cn.M(1.0f);
        if (view instanceof flb) {
            flb flbVar = (flb) view;
            f = pl4.z(1.0f, flbVar.I, 0.15f, 0.85f) * flbVar.H;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof flb) {
            return Math.max(0, getHeight() * (RecyclerView.U(childAt) - 1)) + this.q3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.z3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof flb) {
                float s = cn.s(f, (getChildCount() - 1) - RecyclerView.U(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((flb) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean K1() {
        return ml6.e(8200);
    }

    public final void L1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        glb[] glbVarArr;
        this.j3 = new glb[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            glbVarArr = this.j3;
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
            glbVarArr[i] = obj;
            i++;
        }
        this.j3 = N1(glbVarArr);
        this.k3.f();
        setCategoriesShownT(0.0f);
        boolean z2 = this.B3;
        if (System.currentTimeMillis() - j > 16) {
            z = true;
        }
        S1(z2, z);
    }

    public final void M1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void O1() {
        int M = (cn.M(34.0f) * this.x3) + ((-getScrollToStartWidth()) - Math.max(0, this.r3));
        scrollBy(M, 0);
        post(new gab((t34) this, M));
    }

    public final void P1() {
        C0(-getScrollToStartWidth(), 0, k93.h);
    }

    public void Q1(int i) {
        boolean z;
        if (this.x3 < 0 && i >= 0) {
            this.D3.f(true, i);
        }
        this.x3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof flb) {
                int U = RecyclerView.U(childAt);
                flb flbVar = (flb) childAt;
                if (this.x3 == U - 1) {
                    z = true;
                } else {
                    z = false;
                }
                flbVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void R1(glb glbVar) {
        int i;
        if (this.j3 != null) {
            i = 0;
            while (true) {
                glb[] glbVarArr = this.j3;
                if (i >= glbVarArr.length) {
                    break;
                } else if (glbVarArr[i] == glbVar) {
                    break;
                } else {
                    i++;
                }
            }
            Q1(i);
        }
        i = -1;
        Q1(i);
    }

    public final void S1(boolean z, boolean z2) {
        int length;
        this.B3 = z;
        ?? r5 = z;
        if (this.j3 == null) {
            r5 = 0;
        }
        if (this.z3 == ((float) r5)) {
            return;
        }
        ValueAnimator valueAnimator = this.A3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.A3 = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.z3;
            if (r5 != 0) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.A3 = ofFloat;
            ofFloat.addUpdateListener(new nfa(this, (byte) 24));
            this.A3.addListener(new rhb(this, (byte) 2));
            this.A3.setInterpolator(k93.h);
            ValueAnimator valueAnimator2 = this.A3;
            glb[] glbVarArr = this.j3;
            if (glbVarArr == null) {
                length = 5;
            } else {
                length = glbVarArr.length;
            }
            valueAnimator2.setDuration(length * 120);
            this.A3.start();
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
            if (!(H instanceof flb) || H.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jlb.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.x3;
    }

    public glb getSelectedCategory() {
        int i;
        glb[] glbVarArr = this.j3;
        if (glbVarArr != null && (i = this.x3) >= 0 && i < glbVarArr.length) {
            return glbVarArr[i];
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        S1(this.B3, false);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a79 a79Var = this.w3;
        if (a79Var != null) {
            a79Var.requestLayout();
        }
    }

    @Override
    public final void q0(int i) {
        boolean z;
        boolean z2;
        cxc cxcVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof flb) {
                z = true;
            } else {
                if (childAt.getRight() > this.r3) {
                    z2 = false;
                }
                z = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        boolean z3 = this.u3;
        if (z3 != z2) {
            this.u3 = z2;
            cxc cxcVar2 = this.s3;
            if (cxcVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3));
                }
                cxcVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (cxcVar = this.s3) != null) {
            cxcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3))));
        }
        if (this.v3 != z) {
            this.v3 = z;
            cxc cxcVar3 = this.t3;
            if (cxcVar3 != null) {
                cxcVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override
    public void setBackgroundColor(int i) {
        Paint paint = this.o3;
        if (paint == null) {
            paint = new Paint(1);
            this.o3 = paint;
        }
        paint.setColor(i);
        Drawable mutate = getContext().getResources().getDrawable(2131231236).mutate();
        this.m3 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231235).mutate();
        this.n3 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public void setDontOccupyWidth(int i) {
        this.r3 = i;
    }

    public void setOnCategoryClick(cxc cxcVar) {
        this.y3 = cxcVar;
    }

    public void setOnScrollFully(cxc cxcVar) {
        this.t3 = cxcVar;
    }

    public void setOnScrollIntoOccupiedWidth(cxc cxcVar) {
        this.s3 = cxcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.i3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.p3.setColor(d7c.u0(d7c.c6, this.r2));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public glb[] N1(glb[] glbVarArr) {
        return glbVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
