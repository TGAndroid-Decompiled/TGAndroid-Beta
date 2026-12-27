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
public abstract class bmb extends oo9 implements hrd {
    public static final zlb I3 = new z91();
    public static final amb J3 = new z91();
    public ValueAnimator A3;
    public boolean B3;
    public final go C3;
    public final go D3;
    public final RectF E3;
    public final RectF F3;
    public final RectF G3;
    public boolean H3;
    public float i3;
    public ylb[] j3;
    public final tlb k3;
    public final go l3;
    public Drawable m3;
    public Drawable n3;
    public Paint o3;
    public final Paint p3;
    public int q3;
    public int r3;
    public qhe s3;
    public qhe t3;
    public boolean u3;
    public boolean v3;
    public u79 w3;
    public int x3;
    public qhe y3;
    public float z3;

    public bmb(int i, krd krdVar, Context context) {
        super(context, krdVar);
        this.i3 = 6.5f;
        this.j3 = null;
        d93 d93Var = d93.h;
        this.l3 = new go(360L, this, d93Var);
        Paint paint = new Paint(1);
        this.p3 = paint;
        this.x3 = -1;
        this.z3 = 0.0f;
        this.B3 = true;
        this.C3 = new go(350L, this, d93Var);
        this.D3 = new go(350L, this, d93Var);
        this.E3 = new RectF();
        this.F3 = new RectF();
        this.G3 = new RectF();
        setPadding(0, 0, an.M(2.0f), 0);
        tlb tlbVar = new tlb(this);
        this.k3 = tlbVar;
        setAdapter(tlbVar);
        xh6 xh6Var = new xh6();
        setLayoutManager(xh6Var);
        xh6Var.i1(0);
        setSelectorRadius(an.M(15.0f));
        setSelectorType(1);
        int i2 = ord.c6;
        qsd.l(this, 20, i2, krdVar);
        paint.setColor(ord.u0(i2, this.r2));
        setWillNotDraw(false);
        setOnItemClickListener(new ig9(this, (byte) 18));
        long currentTimeMillis = System.currentTimeMillis();
        I3.c(mfe.w0, Integer.valueOf(i), new z54(this, currentTimeMillis, (byte) 1));
    }

    public static void I1(bmb bmbVar, float f) {
        bmbVar.setCategoriesShownT(f);
    }

    public static void J1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - an.M(1.0f);
        if (view instanceof xlb) {
            xlb xlbVar = (xlb) view;
            f = kl4.z(1.0f, xlbVar.I, 0.15f, 0.85f) * xlbVar.H;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof xlb) {
            return Math.max(0, getHeight() * (RecyclerView.U(childAt) - 1)) + this.q3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.z3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof xlb) {
                float s = an.s(f, (getChildCount() - 1) - RecyclerView.U(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((xlb) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean K1() {
        return il6.e(8200);
    }

    public final void L1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        ylb[] ylbVarArr;
        this.j3 = new ylb[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            ylbVarArr = this.j3;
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
            ylbVarArr[i] = obj;
            i++;
        }
        this.j3 = N1(ylbVarArr);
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
        int M = (an.M(34.0f) * this.x3) + ((-getScrollToStartWidth()) - Math.max(0, this.r3));
        scrollBy(M, 0);
        post(new tcb((q34) this, M));
    }

    public final void P1() {
        C0(-getScrollToStartWidth(), 0, d93.h);
    }

    public void Q1(int i) {
        boolean z;
        if (this.x3 < 0 && i >= 0) {
            this.D3.f(true, i);
        }
        this.x3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof xlb) {
                int U = RecyclerView.U(childAt);
                xlb xlbVar = (xlb) childAt;
                if (this.x3 == U - 1) {
                    z = true;
                } else {
                    z = false;
                }
                xlbVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void R1(ylb ylbVar) {
        int i;
        if (this.j3 != null) {
            i = 0;
            while (true) {
                ylb[] ylbVarArr = this.j3;
                if (i >= ylbVarArr.length) {
                    break;
                } else if (ylbVarArr[i] == ylbVar) {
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
            ofFloat.addUpdateListener(new fga(this, (byte) 24));
            this.A3.addListener(new wcb(this, (byte) 3));
            this.A3.setInterpolator(d93.h);
            ValueAnimator valueAnimator2 = this.A3;
            ylb[] ylbVarArr = this.j3;
            if (ylbVarArr == null) {
                length = 5;
            } else {
                length = ylbVarArr.length;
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
            if (!(H instanceof xlb) || H.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bmb.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.x3;
    }

    public ylb getSelectedCategory() {
        int i;
        ylb[] ylbVarArr = this.j3;
        if (ylbVarArr != null && (i = this.x3) >= 0 && i < ylbVarArr.length) {
            return ylbVarArr[i];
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
        u79 u79Var = this.w3;
        if (u79Var != null) {
            u79Var.requestLayout();
        }
    }

    @Override
    public final void q0(int i) {
        boolean z;
        boolean z2;
        qhe qheVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof xlb) {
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
            qhe qheVar2 = this.s3;
            if (qheVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3));
                }
                qheVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (qheVar = this.s3) != null) {
            qheVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3))));
        }
        if (this.v3 != z) {
            this.v3 = z;
            qhe qheVar3 = this.t3;
            if (qheVar3 != null) {
                qheVar3.a(Boolean.valueOf(z));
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

    public void setOnCategoryClick(qhe qheVar) {
        this.y3 = qheVar;
    }

    public void setOnScrollFully(qhe qheVar) {
        this.t3 = qheVar;
    }

    public void setOnScrollIntoOccupiedWidth(qhe qheVar) {
        this.s3 = qheVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.i3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.p3.setColor(ord.u0(ord.c6, this.r2));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public ylb[] N1(ylb[] ylbVarArr) {
        return ylbVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
