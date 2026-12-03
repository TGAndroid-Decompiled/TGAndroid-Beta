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
public abstract class m8b extends lc9 implements otb {
    public static final k8b F3 = new z71();
    public static final l8b G3 = new z71();
    public final tm A3;
    public final RectF B3;
    public final RectF C3;
    public final RectF D3;
    public boolean E3;
    public float f3;
    public j8b[] g3;
    public final e8b h3;
    public final tm i3;
    public Drawable j3;
    public Drawable k3;
    public Paint l3;
    public final Paint m3;
    public int n3;
    public int o3;
    public pic p3;
    public pic q3;
    public boolean r3;
    public boolean s3;
    public xv8 t3;
    public int u3;
    public pic v3;
    public float w3;
    public ValueAnimator x3;
    public boolean y3;
    public final tm z3;

    public m8b(int i, rtb rtbVar, Context context) {
        super(context, rtbVar);
        this.f3 = 6.5f;
        this.g3 = null;
        j63 j63Var = j63.h;
        this.i3 = new tm(360L, this, j63Var);
        Paint paint = new Paint(1);
        this.m3 = paint;
        this.u3 = -1;
        this.w3 = 0.0f;
        this.y3 = true;
        this.z3 = new tm(350L, this, j63Var);
        this.A3 = new tm(350L, this, j63Var);
        this.B3 = new RectF();
        this.C3 = new RectF();
        this.D3 = new RectF();
        setPadding(0, 0, ol.M(2.0f), 0);
        e8b e8bVar = new e8b(this);
        this.h3 = e8bVar;
        setAdapter(e8bVar);
        u86 u86Var = new u86();
        setLayoutManager(u86Var);
        u86Var.i1(0);
        setSelectorRadius(ol.M(15.0f));
        setSelectorType(1);
        int i2 = wtb.i6;
        uub.l(this, 20, i2, rtbVar);
        paint.setColor(wtb.v0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new c99(this, (byte) 16));
        long currentTimeMillis = System.currentTimeMillis();
        F3.c(xgc.t0, Integer.valueOf(i), new f14(this, currentTimeMillis, (byte) 1));
    }

    public static void G1(m8b m8bVar, float f) {
        m8bVar.setCategoriesShownT(f);
    }

    public static void H1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - ol.M(1.0f);
        if (view instanceof i8b) {
            i8b i8bVar = (i8b) view;
            f = ig4.A(1.0f, i8bVar.F, 0.15f, 0.85f) * i8bVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof i8b) {
            return Math.max(0, getHeight() * (RecyclerView.S(childAt) - 1)) + this.n3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.w3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof i8b) {
                float s = ol.s(f, (getChildCount() - 1) - RecyclerView.S(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((i8b) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean I1() {
        return fc6.e(8200);
    }

    public final void J1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        j8b[] j8bVarArr;
        this.g3 = new j8b[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            j8bVarArr = this.g3;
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
            j8bVarArr[i] = obj;
            i++;
        }
        this.g3 = L1(j8bVarArr);
        this.h3.f();
        setCategoriesShownT(0.0f);
        boolean z2 = this.y3;
        if (System.currentTimeMillis() - j > 16) {
            z = true;
        }
        Q1(z2, z);
    }

    public final void K1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void M1() {
        int M = (ol.M(34.0f) * this.u3) + ((-getScrollToStartWidth()) - Math.max(0, this.o3));
        scrollBy(M, 0);
        post(new eoa((uy3) this, M));
    }

    public final void N1() {
        A0(-getScrollToStartWidth(), 0, j63.h);
    }

    public void O1(int i) {
        boolean z;
        if (this.u3 < 0 && i >= 0) {
            this.A3.e(true, i);
        }
        this.u3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof i8b) {
                int S = RecyclerView.S(childAt);
                i8b i8bVar = (i8b) childAt;
                if (this.u3 == S - 1) {
                    z = true;
                } else {
                    z = false;
                }
                i8bVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void P1(j8b j8bVar) {
        int i;
        if (this.g3 != null) {
            i = 0;
            while (true) {
                j8b[] j8bVarArr = this.g3;
                if (i >= j8bVarArr.length) {
                    break;
                } else if (j8bVarArr[i] == j8bVar) {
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
            ofFloat.addUpdateListener(new cja(this, (byte) 14));
            this.x3.addListener(new qb9(this, (byte) 23));
            this.x3.setInterpolator(j63.h);
            ValueAnimator valueAnimator2 = this.x3;
            j8b[] j8bVarArr = this.g3;
            if (j8bVarArr == null) {
                length = 5;
            } else {
                length = j8bVarArr.length;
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
            if (!(F instanceof i8b) || F.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m8b.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.u3;
    }

    public j8b getSelectedCategory() {
        int i;
        j8b[] j8bVarArr = this.g3;
        if (j8bVarArr != null && (i = this.u3) >= 0 && i < j8bVarArr.length) {
            return j8bVarArr[i];
        }
        return null;
    }

    @Override
    public final void o0(int i) {
        boolean z;
        boolean z2;
        pic picVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof i8b) {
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
            pic picVar2 = this.p3;
            if (picVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3));
                }
                picVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (picVar = this.p3) != null) {
            picVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3))));
        }
        if (this.s3 != z) {
            this.s3 = z;
            pic picVar3 = this.q3;
            if (picVar3 != null) {
                picVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q1(this.y3, false);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        xv8 xv8Var = this.t3;
        if (xv8Var != null) {
            xv8Var.requestLayout();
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

    public void setOnCategoryClick(pic picVar) {
        this.v3 = picVar;
    }

    public void setOnScrollFully(pic picVar) {
        this.q3 = picVar;
    }

    public void setOnScrollIntoOccupiedWidth(pic picVar) {
        this.p3 = picVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.f3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.m3.setColor(wtb.v0(wtb.i6, this.o2));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public j8b[] L1(j8b[] j8bVarArr) {
        return j8bVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
