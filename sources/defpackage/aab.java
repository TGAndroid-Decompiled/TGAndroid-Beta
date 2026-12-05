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
public abstract class aab extends td9 implements evb {
    public static final y9b F3 = new a81();
    public static final z9b G3 = new a81();
    public final um A3;
    public final RectF B3;
    public final RectF C3;
    public final RectF D3;
    public boolean E3;
    public float f3;
    public x9b[] g3;
    public final s9b h3;
    public final um i3;
    public Drawable j3;
    public Drawable k3;
    public Paint l3;
    public final Paint m3;
    public int n3;
    public int o3;
    public fkc p3;
    public fkc q3;
    public boolean r3;
    public boolean s3;
    public fx8 t3;
    public int u3;
    public fkc v3;
    public float w3;
    public ValueAnimator x3;
    public boolean y3;
    public final um z3;

    public aab(int i, hvb hvbVar, Context context) {
        super(context, hvbVar);
        this.f3 = 6.5f;
        this.g3 = null;
        j63 j63Var = j63.h;
        this.i3 = new um(360L, this, j63Var);
        Paint paint = new Paint(1);
        this.m3 = paint;
        this.u3 = -1;
        this.w3 = 0.0f;
        this.y3 = true;
        this.z3 = new um(350L, this, j63Var);
        this.A3 = new um(350L, this, j63Var);
        this.B3 = new RectF();
        this.C3 = new RectF();
        this.D3 = new RectF();
        setPadding(0, 0, pl.M(2.0f), 0);
        s9b s9bVar = new s9b(this);
        this.h3 = s9bVar;
        setAdapter(s9bVar);
        g96 g96Var = new g96();
        setLayoutManager(g96Var);
        g96Var.i1(0);
        setSelectorRadius(pl.M(15.0f));
        setSelectorType(1);
        int i2 = lvb.i6;
        jwb.l(this, 20, i2, hvbVar);
        paint.setColor(lvb.v0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new la9(this, (byte) 16));
        long currentTimeMillis = System.currentTimeMillis();
        F3.c(nic.t0, Integer.valueOf(i), new g14(this, currentTimeMillis, (byte) 1));
    }

    public static void F1(aab aabVar, float f) {
        aabVar.setCategoriesShownT(f);
    }

    public static void G1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - pl.M(1.0f);
        if (view instanceof w9b) {
            w9b w9bVar = (w9b) view;
            f = tg4.A(1.0f, w9bVar.F, 0.15f, 0.85f) * w9bVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof w9b) {
            return Math.max(0, getHeight() * (RecyclerView.S(childAt) - 1)) + this.n3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.w3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof w9b) {
                float s = pl.s(f, (getChildCount() - 1) - RecyclerView.S(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((w9b) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean H1() {
        return rc6.e(8200);
    }

    public final void I1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        x9b[] x9bVarArr;
        this.g3 = new x9b[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            x9bVarArr = this.g3;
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
            x9bVarArr[i] = obj;
            i++;
        }
        this.g3 = K1(x9bVarArr);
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
        int M = (pl.M(34.0f) * this.u3) + ((-getScrollToStartWidth()) - Math.max(0, this.o3));
        scrollBy(M, 0);
        post(new yma((wy3) this, M));
    }

    public final void M1() {
        A0(-getScrollToStartWidth(), 0, j63.h);
    }

    public void N1(int i) {
        boolean z;
        if (this.u3 < 0 && i >= 0) {
            this.A3.e(true, i);
        }
        this.u3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof w9b) {
                int S = RecyclerView.S(childAt);
                w9b w9bVar = (w9b) childAt;
                if (this.u3 == S - 1) {
                    z = true;
                } else {
                    z = false;
                }
                w9bVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void O1(x9b x9bVar) {
        int i;
        if (this.g3 != null) {
            i = 0;
            while (true) {
                x9b[] x9bVarArr = this.g3;
                if (i >= x9bVarArr.length) {
                    break;
                } else if (x9bVarArr[i] == x9bVar) {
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
            ofFloat.addUpdateListener(new saa(this, (byte) 18));
            this.x3.addListener(new x49(this, (byte) 27));
            this.x3.setInterpolator(j63.h);
            ValueAnimator valueAnimator2 = this.x3;
            x9b[] x9bVarArr = this.g3;
            if (x9bVarArr == null) {
                length = 5;
            } else {
                length = x9bVarArr.length;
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
            if (!(F instanceof w9b) || F.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aab.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.u3;
    }

    public x9b getSelectedCategory() {
        int i;
        x9b[] x9bVarArr = this.g3;
        if (x9bVarArr != null && (i = this.u3) >= 0 && i < x9bVarArr.length) {
            return x9bVarArr[i];
        }
        return null;
    }

    @Override
    public final void o0(int i) {
        boolean z;
        boolean z2;
        fkc fkcVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof w9b) {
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
            fkc fkcVar2 = this.p3;
            if (fkcVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3));
                }
                fkcVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (fkcVar = this.p3) != null) {
            fkcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3))));
        }
        if (this.s3 != z) {
            this.s3 = z;
            fkc fkcVar3 = this.q3;
            if (fkcVar3 != null) {
                fkcVar3.a(Boolean.valueOf(z));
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
        fx8 fx8Var = this.t3;
        if (fx8Var != null) {
            fx8Var.requestLayout();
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

    public void setOnCategoryClick(fkc fkcVar) {
        this.v3 = fkcVar;
    }

    public void setOnScrollFully(fkc fkcVar) {
        this.q3 = fkcVar;
    }

    public void setOnScrollIntoOccupiedWidth(fkc fkcVar) {
        this.p3 = fkcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.f3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.m3.setColor(lvb.v0(lvb.i6, this.o2));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public x9b[] K1(x9b[] x9bVarArr) {
        return x9bVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
