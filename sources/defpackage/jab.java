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
public abstract class jab extends ce9 implements kvb {
    public static final hab G3 = new f81();
    public static final iab H3 = new f81();
    public final zm A3;
    public final zm B3;
    public final RectF C3;
    public final RectF D3;
    public final RectF E3;
    public boolean F3;
    public float g3;
    public gab[] h3;
    public final bab i3;
    public final zm j3;
    public Drawable k3;
    public Drawable l3;
    public Paint m3;
    public final Paint n3;
    public int o3;
    public int p3;
    public mkc q3;
    public mkc r3;
    public boolean s3;
    public boolean t3;
    public ox8 u3;
    public int v3;
    public mkc w3;
    public float x3;
    public ValueAnimator y3;
    public boolean z3;

    public jab(int i, nvb nvbVar, Context context) {
        super(context, nvbVar);
        this.g3 = 6.5f;
        this.h3 = null;
        n63 n63Var = n63.h;
        this.j3 = new zm(360L, this, n63Var);
        Paint paint = new Paint(1);
        this.n3 = paint;
        this.v3 = -1;
        this.x3 = 0.0f;
        this.z3 = true;
        this.A3 = new zm(350L, this, n63Var);
        this.B3 = new zm(350L, this, n63Var);
        this.C3 = new RectF();
        this.D3 = new RectF();
        this.E3 = new RectF();
        setPadding(0, 0, ul.M(2.0f), 0);
        bab babVar = new bab(this);
        this.i3 = babVar;
        setAdapter(babVar);
        l96 l96Var = new l96();
        setLayoutManager(l96Var);
        l96Var.i1(0);
        setSelectorRadius(ul.M(15.0f));
        setSelectorType(1);
        int i2 = svb.i6;
        qwb.l(this, 20, i2, nvbVar);
        paint.setColor(svb.w0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new ua9(this, (byte) 16));
        long currentTimeMillis = System.currentTimeMillis();
        G3.c(uic.t0, Integer.valueOf(i), new k14(this, currentTimeMillis, (byte) 1));
    }

    public static void G1(jab jabVar, float f) {
        jabVar.setCategoriesShownT(f);
    }

    public static void H1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - ul.M(1.0f);
        if (view instanceof fab) {
            fab fabVar = (fab) view;
            f = xg4.A(1.0f, fabVar.F, 0.15f, 0.85f) * fabVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof fab) {
            return Math.max(0, getHeight() * (RecyclerView.S(childAt) - 1)) + this.o3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.x3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof fab) {
                float s = ul.s(f, (getChildCount() - 1) - RecyclerView.S(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((fab) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean I1() {
        return wc6.e(8200);
    }

    public final void J1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        gab[] gabVarArr;
        this.h3 = new gab[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            gabVarArr = this.h3;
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
            gabVarArr[i] = obj;
            i++;
        }
        this.h3 = L1(gabVarArr);
        this.i3.f();
        setCategoriesShownT(0.0f);
        boolean z2 = this.z3;
        if (System.currentTimeMillis() - j > 16) {
            z = true;
        }
        Q1(z2, z);
    }

    public final void K1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void M1() {
        int M = (ul.M(34.0f) * this.v3) + ((-getScrollToStartWidth()) - Math.max(0, this.p3));
        scrollBy(M, 0);
        post(new kna((az3) this, M));
    }

    public final void N1() {
        A0(-getScrollToStartWidth(), 0, n63.h);
    }

    public void O1(int i) {
        boolean z;
        if (this.v3 < 0 && i >= 0) {
            this.B3.e(true, i);
        }
        this.v3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof fab) {
                int S = RecyclerView.S(childAt);
                fab fabVar = (fab) childAt;
                if (this.v3 == S - 1) {
                    z = true;
                } else {
                    z = false;
                }
                fabVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void P1(gab gabVar) {
        int i;
        if (this.h3 != null) {
            i = 0;
            while (true) {
                gab[] gabVarArr = this.h3;
                if (i >= gabVarArr.length) {
                    break;
                } else if (gabVarArr[i] == gabVar) {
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
        this.z3 = z;
        ?? r5 = z;
        if (this.h3 == null) {
            r5 = 0;
        }
        if (this.x3 == ((float) r5)) {
            return;
        }
        ValueAnimator valueAnimator = this.y3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.y3 = null;
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.x3;
            if (r5 != 0) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.y3 = ofFloat;
            ofFloat.addUpdateListener(new dba(this, (byte) 18));
            this.y3.addListener(new g59(this, (byte) 27));
            this.y3.setInterpolator(n63.h);
            ValueAnimator valueAnimator2 = this.y3;
            gab[] gabVarArr = this.h3;
            if (gabVarArr == null) {
                length = 5;
            } else {
                length = gabVarArr.length;
            }
            valueAnimator2.setDuration(length * 120);
            this.y3.start();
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
            View F = F(motionEvent.getX(), motionEvent.getY());
            if (!(F instanceof fab) || F.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jab.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.v3;
    }

    public gab getSelectedCategory() {
        int i;
        gab[] gabVarArr = this.h3;
        if (gabVarArr != null && (i = this.v3) >= 0 && i < gabVarArr.length) {
            return gabVarArr[i];
        }
        return null;
    }

    @Override
    public final void o0(int i) {
        boolean z;
        boolean z2;
        mkc mkcVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof fab) {
                z = true;
            } else {
                if (childAt.getRight() > this.p3) {
                    z2 = false;
                }
                z = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        boolean z3 = this.s3;
        if (z3 != z2) {
            this.s3 = z2;
            mkc mkcVar2 = this.q3;
            if (mkcVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.o3 - this.p3));
                }
                mkcVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (mkcVar = this.q3) != null) {
            mkcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.o3 - this.p3))));
        }
        if (this.t3 != z) {
            this.t3 = z;
            mkc mkcVar3 = this.r3;
            if (mkcVar3 != null) {
                mkcVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q1(this.z3, false);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ox8 ox8Var = this.u3;
        if (ox8Var != null) {
            ox8Var.requestLayout();
        }
    }

    @Override
    public void setBackgroundColor(int i) {
        Paint paint = this.m3;
        if (paint == null) {
            paint = new Paint(1);
            this.m3 = paint;
        }
        paint.setColor(i);
        Drawable mutate = getContext().getResources().getDrawable(2131231233).mutate();
        this.k3 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231232).mutate();
        this.l3 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public void setDontOccupyWidth(int i) {
        this.p3 = i;
    }

    public void setOnCategoryClick(mkc mkcVar) {
        this.w3 = mkcVar;
    }

    public void setOnScrollFully(mkc mkcVar) {
        this.r3 = mkcVar;
    }

    public void setOnScrollIntoOccupiedWidth(mkc mkcVar) {
        this.q3 = mkcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.g3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.n3.setColor(svb.w0(svb.i6, this.o2));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public gab[] L1(gab[] gabVarArr) {
        return gabVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
