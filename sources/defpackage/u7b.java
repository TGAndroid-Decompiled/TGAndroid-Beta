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
public abstract class u7b extends ub9 implements xsb {
    public static final s7b F3 = new n71();
    public static final t7b G3 = new n71();
    public final lm A3;
    public final RectF B3;
    public final RectF C3;
    public final RectF D3;
    public boolean E3;
    public float f3;
    public r7b[] g3;
    public final m7b h3;
    public final lm i3;
    public Drawable j3;
    public Drawable k3;
    public Paint l3;
    public final Paint m3;
    public int n3;
    public int o3;
    public vhc p3;
    public vhc q3;
    public boolean r3;
    public boolean s3;
    public iv8 t3;
    public int u3;
    public vhc v3;
    public float w3;
    public ValueAnimator x3;
    public boolean y3;
    public final lm z3;

    public u7b(int i, atb atbVar, Context context) {
        super(context, atbVar);
        this.f3 = 6.5f;
        this.g3 = null;
        q53 q53Var = q53.h;
        this.i3 = new lm(360L, this, q53Var);
        Paint paint = new Paint(1);
        this.m3 = paint;
        this.u3 = -1;
        this.w3 = 0.0f;
        this.y3 = true;
        this.z3 = new lm(350L, this, q53Var);
        this.A3 = new lm(350L, this, q53Var);
        this.B3 = new RectF();
        this.C3 = new RectF();
        this.D3 = new RectF();
        setPadding(0, 0, gl.M(2.0f), 0);
        m7b m7bVar = new m7b(this);
        this.h3 = m7bVar;
        setAdapter(m7bVar);
        a86 a86Var = new a86();
        setLayoutManager(a86Var);
        a86Var.i1(0);
        setSelectorRadius(gl.M(15.0f));
        setSelectorType(1);
        int i2 = etb.i6;
        cub.l(this, 20, i2, atbVar);
        paint.setColor(etb.v0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new l89(this, (byte) 16));
        long currentTimeMillis = System.currentTimeMillis();
        F3.c(dgc.t0, Integer.valueOf(i), new k04(this, currentTimeMillis, (byte) 1));
    }

    public static void F1(u7b u7bVar, float f) {
        u7bVar.setCategoriesShownT(f);
    }

    public static void G1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - gl.M(1.0f);
        if (view instanceof q7b) {
            q7b q7bVar = (q7b) view;
            f = nf4.A(1.0f, q7bVar.F, 0.15f, 0.85f) * q7bVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof q7b) {
            return Math.max(0, getHeight() * (RecyclerView.S(childAt) - 1)) + this.n3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.w3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof q7b) {
                float s = gl.s(f, (getChildCount() - 1) - RecyclerView.S(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((q7b) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean H1() {
        return mb6.e(8200);
    }

    public final void I1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        r7b[] r7bVarArr;
        this.g3 = new r7b[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            r7bVarArr = this.g3;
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
            r7bVarArr[i] = obj;
            i++;
        }
        this.g3 = K1(r7bVarArr);
        this.h3.f();
        setCategoriesShownT(0.0f);
        boolean z2 = this.y3;
        if (System.currentTimeMillis() - j > 16) {
            z = true;
        }
        P1(z2, z);
    }

    public final void J1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void L1() {
        int M = (gl.M(34.0f) * this.u3) + ((-getScrollToStartWidth()) - Math.max(0, this.o3));
        scrollBy(M, 0);
        post(new ona((ay3) this, M));
    }

    public final void M1() {
        A0(-getScrollToStartWidth(), 0, q53.h);
    }

    public void N1(int i) {
        boolean z;
        if (this.u3 < 0 && i >= 0) {
            this.A3.e(true, i);
        }
        this.u3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof q7b) {
                int S = RecyclerView.S(childAt);
                q7b q7bVar = (q7b) childAt;
                if (this.u3 == S - 1) {
                    z = true;
                } else {
                    z = false;
                }
                q7bVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void O1(r7b r7bVar) {
        int i;
        if (this.g3 != null) {
            i = 0;
            while (true) {
                r7b[] r7bVarArr = this.g3;
                if (i >= r7bVarArr.length) {
                    break;
                } else if (r7bVarArr[i] == r7bVar) {
                    break;
                } else {
                    i++;
                }
            }
            N1(i);
        }
        i = -1;
        N1(i);
    }

    public final void P1(boolean z, boolean z2) {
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
            ofFloat.addUpdateListener(new nia(this, (byte) 14));
            this.x3.addListener(new za9(this, (byte) 23));
            this.x3.setInterpolator(q53.h);
            ValueAnimator valueAnimator2 = this.x3;
            r7b[] r7bVarArr = this.g3;
            if (r7bVarArr == null) {
                length = 5;
            } else {
                length = r7bVarArr.length;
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
            View F = F(motionEvent.getX(), motionEvent.getY());
            if (!(F instanceof q7b) || F.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u7b.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.u3;
    }

    public r7b getSelectedCategory() {
        int i;
        r7b[] r7bVarArr = this.g3;
        if (r7bVarArr != null && (i = this.u3) >= 0 && i < r7bVarArr.length) {
            return r7bVarArr[i];
        }
        return null;
    }

    @Override
    public final void o0(int i) {
        boolean z;
        boolean z2;
        vhc vhcVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof q7b) {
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
            vhc vhcVar2 = this.p3;
            if (vhcVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3));
                }
                vhcVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (vhcVar = this.p3) != null) {
            vhcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3))));
        }
        if (this.s3 != z) {
            this.s3 = z;
            vhc vhcVar3 = this.q3;
            if (vhcVar3 != null) {
                vhcVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        P1(this.y3, false);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        iv8 iv8Var = this.t3;
        if (iv8Var != null) {
            iv8Var.requestLayout();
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
        Drawable mutate = getContext().getResources().getDrawable(2131231233).mutate();
        this.j3 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231232).mutate();
        this.k3 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public void setDontOccupyWidth(int i) {
        this.o3 = i;
    }

    public void setOnCategoryClick(vhc vhcVar) {
        this.v3 = vhcVar;
    }

    public void setOnScrollFully(vhc vhcVar) {
        this.q3 = vhcVar;
    }

    public void setOnScrollIntoOccupiedWidth(vhc vhcVar) {
        this.p3 = vhcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.f3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.m3.setColor(etb.v0(etb.i6, this.o2));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public r7b[] K1(r7b[] r7bVarArr) {
        return r7bVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
