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
public abstract class p5b extends u99 implements tqb {
    public static final n5b F3 = new b81();
    public static final o5b G3 = new b81();
    public final mn A3;
    public final RectF B3;
    public final RectF C3;
    public final RectF D3;
    public boolean E3;
    public float f3;
    public m5b[] g3;
    public final h5b h3;
    public final mn i3;
    public Drawable j3;
    public Drawable k3;
    public Paint l3;
    public final Paint m3;
    public int n3;
    public int o3;
    public rfc p3;
    public rfc q3;
    public boolean r3;
    public boolean s3;
    public fi9 t3;
    public int u3;
    public rfc v3;
    public float w3;
    public ValueAnimator x3;
    public boolean y3;
    public final mn z3;

    public p5b(int i, wqb wqbVar, Context context) {
        super(context, wqbVar);
        this.f3 = 6.5f;
        this.g3 = null;
        r53 r53Var = r53.h;
        this.i3 = new mn(360L, this, r53Var);
        Paint paint = new Paint(1);
        this.m3 = paint;
        this.u3 = -1;
        this.w3 = 0.0f;
        this.y3 = true;
        this.z3 = new mn(350L, this, r53Var);
        this.A3 = new mn(350L, this, r53Var);
        this.B3 = new RectF();
        this.C3 = new RectF();
        this.D3 = new RectF();
        setPadding(0, 0, hm.L(2.0f), 0);
        h5b h5bVar = new h5b(this);
        this.h3 = h5bVar;
        setAdapter(h5bVar);
        v66 v66Var = new v66();
        setLayoutManager(v66Var);
        v66Var.i1(0);
        setSelectorRadius(hm.L(15.0f));
        setSelectorType(1);
        int i2 = brb.i6;
        asb.l(this, 20, i2, wqbVar);
        paint.setColor(brb.v0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new u59(this, (byte) 17));
        long currentTimeMillis = System.currentTimeMillis();
        F3.c(aec.t0, Integer.valueOf(i), new h04(this, currentTimeMillis, (byte) 1));
    }

    public static void B1(p5b p5bVar, float f) {
        p5bVar.setCategoriesShownT(f);
    }

    public static void C1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - hm.L(1.0f);
        if (view instanceof l5b) {
            l5b l5bVar = (l5b) view;
            f = te4.A(1.0f, l5bVar.F, 0.15f, 0.85f) * l5bVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof l5b) {
            return Math.max(0, getHeight() * (RecyclerView.S(childAt) - 1)) + this.n3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.w3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof l5b) {
                float s = hm.s(f, (getChildCount() - 1) - RecyclerView.S(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((l5b) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean D1() {
        return ga6.e(8200);
    }

    public final void E1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        m5b[] m5bVarArr;
        this.g3 = new m5b[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            m5bVarArr = this.g3;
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
            m5bVarArr[i] = obj;
            i++;
        }
        this.g3 = G1(m5bVarArr);
        this.h3.f();
        setCategoriesShownT(0.0f);
        boolean z2 = this.y3;
        if (System.currentTimeMillis() - j > 16) {
            z = true;
        }
        L1(z2, z);
    }

    public final void F1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void H1() {
        int L = (hm.L(34.0f) * this.u3) + ((-getScrollToStartWidth()) - Math.max(0, this.o3));
        scrollBy(L, 0);
        post(new mma((xx3) this, L));
    }

    public final void I1() {
        y0(-getScrollToStartWidth(), 0, r53.h);
    }

    public void J1(int i) {
        boolean z;
        if (this.u3 < 0 && i >= 0) {
            this.A3.e(true, i);
        }
        this.u3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof l5b) {
                int S = RecyclerView.S(childAt);
                l5b l5bVar = (l5b) childAt;
                if (this.u3 == S - 1) {
                    z = true;
                } else {
                    z = false;
                }
                l5bVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void K1(m5b m5bVar) {
        int i;
        if (this.g3 != null) {
            i = 0;
            while (true) {
                m5b[] m5bVarArr = this.g3;
                if (i >= m5bVarArr.length) {
                    break;
                } else if (m5bVarArr[i] == m5bVar) {
                    break;
                } else {
                    i++;
                }
            }
            J1(i);
        }
        i = -1;
        J1(i);
    }

    public final void L1(boolean z, boolean z2) {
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
            ofFloat.addUpdateListener(new pia(this, (byte) 12));
            this.x3.addListener(new z89(this, (byte) 23));
            this.x3.setInterpolator(r53.h);
            ValueAnimator valueAnimator2 = this.x3;
            m5b[] m5bVarArr = this.g3;
            if (m5bVarArr == null) {
                length = 5;
            } else {
                length = m5bVarArr.length;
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
            if (!(F instanceof l5b) || F.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p5b.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.u3;
    }

    public m5b getSelectedCategory() {
        int i;
        m5b[] m5bVarArr = this.g3;
        if (m5bVarArr != null && (i = this.u3) >= 0 && i < m5bVarArr.length) {
            return m5bVarArr[i];
        }
        return null;
    }

    @Override
    public final void n0(int i) {
        boolean z;
        boolean z2;
        rfc rfcVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof l5b) {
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
            rfc rfcVar2 = this.p3;
            if (rfcVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3));
                }
                rfcVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (rfcVar = this.p3) != null) {
            rfcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.n3 - this.o3))));
        }
        if (this.s3 != z) {
            this.s3 = z;
            rfc rfcVar3 = this.q3;
            if (rfcVar3 != null) {
                rfcVar3.a(Boolean.valueOf(z));
            }
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        L1(this.y3, false);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        fi9 fi9Var = this.t3;
        if (fi9Var != null) {
            fi9Var.requestLayout();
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
        Drawable mutate = getContext().getResources().getDrawable(2131231231).mutate();
        this.j3 = mutate;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i, mode));
        Drawable mutate2 = getContext().getResources().getDrawable(2131231230).mutate();
        this.k3 = mutate2;
        mutate2.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public void setDontOccupyWidth(int i) {
        this.o3 = i;
    }

    public void setOnCategoryClick(rfc rfcVar) {
        this.v3 = rfcVar;
    }

    public void setOnScrollFully(rfc rfcVar) {
        this.q3 = rfcVar;
    }

    public void setOnScrollIntoOccupiedWidth(rfc rfcVar) {
        this.p3 = rfcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.f3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.m3.setColor(brb.v0(brb.i6, this.o2));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public m5b[] G1(m5b[] m5bVarArr) {
        return m5bVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
