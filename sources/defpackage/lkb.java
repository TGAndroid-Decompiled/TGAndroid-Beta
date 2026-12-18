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
public abstract class lkb extends bn9 implements c6c {
    public static final jkb J3 = new e91();
    public static final kkb K3 = new e91();
    public float A3;
    public ValueAnimator B3;
    public boolean C3;
    public final hn D3;
    public final hn E3;
    public final RectF F3;
    public final RectF G3;
    public final RectF H3;
    public boolean I3;
    public float j3;
    public ikb[] k3;
    public final dkb l3;
    public final hn m3;
    public Drawable n3;
    public Drawable o3;
    public Paint p3;
    public final Paint q3;
    public int r3;
    public int s3;
    public yvc t3;
    public yvc u3;
    public boolean v3;
    public boolean w3;
    public l69 x3;
    public int y3;
    public yvc z3;

    public lkb(int i, f6c f6cVar, Context context) {
        super(context, f6cVar);
        this.j3 = 6.5f;
        this.k3 = null;
        i83 i83Var = i83.h;
        this.m3 = new hn(360L, this, i83Var);
        Paint paint = new Paint(1);
        this.q3 = paint;
        this.y3 = -1;
        this.A3 = 0.0f;
        this.C3 = true;
        this.D3 = new hn(350L, this, i83Var);
        this.E3 = new hn(350L, this, i83Var);
        this.F3 = new RectF();
        this.G3 = new RectF();
        this.H3 = new RectF();
        setPadding(0, 0, cm.M(2.0f), 0);
        dkb dkbVar = new dkb(this);
        this.l3 = dkbVar;
        setAdapter(dkbVar);
        ug6 ug6Var = new ug6();
        setLayoutManager(ug6Var);
        ug6Var.i1(0);
        setSelectorRadius(cm.M(15.0f));
        setSelectorType(1);
        int i2 = j6c.c6;
        m7c.l(this, 20, i2, f6cVar);
        paint.setColor(j6c.u0(i2, this.r2));
        setWillNotDraw(false);
        setOnItemClickListener(new fj9(this, (byte) 17));
        long currentTimeMillis = System.currentTimeMillis();
        J3.c(ztc.w0, Integer.valueOf(i), new y44(this, currentTimeMillis, (byte) 1));
    }

    public static void G1(lkb lkbVar, float f) {
        lkbVar.setCategoriesShownT(f);
    }

    public static void H1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - cm.M(1.0f);
        if (view instanceof hkb) {
            hkb hkbVar = (hkb) view;
            f = nk4.z(1.0f, hkbVar.I, 0.15f, 0.85f) * hkbVar.H;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof hkb) {
            return Math.max(0, getHeight() * (RecyclerView.U(childAt) - 1)) + this.r3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.A3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof hkb) {
                float s = cm.s(f, (getChildCount() - 1) - RecyclerView.U(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((hkb) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean I1() {
        return fk6.e(8200);
    }

    public final void J1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        ikb[] ikbVarArr;
        this.k3 = new ikb[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            ikbVarArr = this.k3;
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
            ikbVarArr[i] = obj;
            i++;
        }
        this.k3 = L1(ikbVarArr);
        this.l3.f();
        setCategoriesShownT(0.0f);
        boolean z2 = this.C3;
        if (System.currentTimeMillis() - j > 16) {
            z = true;
        }
        Q1(z2, z);
    }

    public final void K1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void M1() {
        int M = (cm.M(34.0f) * this.y3) + ((-getScrollToStartWidth()) - Math.max(0, this.s3));
        scrollBy(M, 0);
        post(new ibb((n24) this, M));
    }

    public final void N1() {
        C0(-getScrollToStartWidth(), 0, i83.h);
    }

    public void O1(int i) {
        boolean z;
        if (this.y3 < 0 && i >= 0) {
            this.E3.e(true, i);
        }
        this.y3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof hkb) {
                int U = RecyclerView.U(childAt);
                hkb hkbVar = (hkb) childAt;
                if (this.y3 == U - 1) {
                    z = true;
                } else {
                    z = false;
                }
                hkbVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void P1(ikb ikbVar) {
        int i;
        if (this.k3 != null) {
            i = 0;
            while (true) {
                ikb[] ikbVarArr = this.k3;
                if (i >= ikbVarArr.length) {
                    break;
                } else if (ikbVarArr[i] == ikbVar) {
                    break;
                } else {
                    i++;
                }
            }
            O1(i);
        }
        i = -1;
        O1(i);
    }

    public final void Q1(boolean z, boolean z2) {
        int length;
        this.C3 = z;
        ?? r5 = z;
        if (this.k3 == null) {
            r5 = 0;
        }
        if (this.A3 == ((float) r5)) {
            return;
        }
        ValueAnimator valueAnimator = this.B3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.B3 = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.A3;
            if (r5 != 0) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.B3 = ofFloat;
            ofFloat.addUpdateListener(new vha(this, (byte) 22));
            this.B3.addListener(new ckb(this, (byte) 0));
            this.B3.setInterpolator(i83.h);
            ValueAnimator valueAnimator2 = this.B3;
            ikb[] ikbVarArr = this.k3;
            if (ikbVarArr == null) {
                length = 5;
            } else {
                length = ikbVarArr.length;
            }
            valueAnimator2.setDuration(length * 120);
            this.B3.start();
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
            if (!(H instanceof hkb) || H.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lkb.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.y3;
    }

    public ikb getSelectedCategory() {
        int i;
        ikb[] ikbVarArr = this.k3;
        if (ikbVarArr != null && (i = this.y3) >= 0 && i < ikbVarArr.length) {
            return ikbVarArr[i];
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q1(this.C3, false);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l69 l69Var = this.x3;
        if (l69Var != null) {
            l69Var.requestLayout();
        }
    }

    @Override
    public final void q0(int i) {
        boolean z;
        boolean z2;
        yvc yvcVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof hkb) {
                z = true;
            } else {
                if (childAt.getRight() > this.s3) {
                    z2 = false;
                }
                z = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        boolean z3 = this.v3;
        if (z3 != z2) {
            this.v3 = z2;
            yvc yvcVar2 = this.t3;
            if (yvcVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.r3 - this.s3));
                }
                yvcVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (yvcVar = this.t3) != null) {
            yvcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.r3 - this.s3))));
        }
        if (this.w3 != z) {
            this.w3 = z;
            yvc yvcVar3 = this.u3;
            if (yvcVar3 != null) {
                yvcVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override
    public void setBackgroundColor(int i) {
        Paint paint = this.p3;
        if (paint == null) {
            paint = new Paint(1);
            this.p3 = paint;
        }
        paint.setColor(i);
        Drawable mutate = getContext().getResources().getDrawable(2131231235).mutate();
        this.n3 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231234).mutate();
        this.o3 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public void setDontOccupyWidth(int i) {
        this.s3 = i;
    }

    public void setOnCategoryClick(yvc yvcVar) {
        this.z3 = yvcVar;
    }

    public void setOnScrollFully(yvc yvcVar) {
        this.u3 = yvcVar;
    }

    public void setOnScrollIntoOccupiedWidth(yvc yvcVar) {
        this.t3 = yvcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.j3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.q3.setColor(j6c.u0(j6c.c6, this.r2));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public ikb[] L1(ikb[] ikbVarArr) {
        return ikbVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
