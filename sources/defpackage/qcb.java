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
public abstract class qcb extends dg9 implements vxb {
    public static final ocb G3 = new n81();
    public static final pcb H3 = new n81();
    public final gn A3;
    public final gn B3;
    public final RectF C3;
    public final RectF D3;
    public final RectF E3;
    public boolean F3;
    public float g3;
    public ncb[] h3;
    public final icb i3;
    public final gn j3;
    public Drawable k3;
    public Drawable l3;
    public Paint m3;
    public final Paint n3;
    public int o3;
    public int p3;
    public xmc q3;
    public xmc r3;
    public boolean s3;
    public boolean t3;
    public pz8 u3;
    public int v3;
    public xmc w3;
    public float x3;
    public ValueAnimator y3;
    public boolean z3;

    public qcb(int i, yxb yxbVar, Context context) {
        super(context, yxbVar);
        this.g3 = 6.5f;
        this.h3 = null;
        f73 f73Var = f73.h;
        this.j3 = new gn(360L, this, f73Var);
        Paint paint = new Paint(1);
        this.n3 = paint;
        this.v3 = -1;
        this.x3 = 0.0f;
        this.z3 = true;
        this.A3 = new gn(350L, this, f73Var);
        this.B3 = new gn(350L, this, f73Var);
        this.C3 = new RectF();
        this.D3 = new RectF();
        this.E3 = new RectF();
        setPadding(0, 0, bm.M(2.0f), 0);
        icb icbVar = new icb(this);
        this.i3 = icbVar;
        setAdapter(icbVar);
        nb6 nb6Var = new nb6();
        setLayoutManager(nb6Var);
        nb6Var.i1(0);
        setSelectorRadius(bm.M(15.0f));
        setSelectorType(1);
        int i2 = cyb.c6;
        ezb.l(this, 20, i2, yxbVar);
        paint.setColor(cyb.u0(i2, this.o2));
        setWillNotDraw(false);
        setOnItemClickListener(new gc9(this, (byte) 17));
        long currentTimeMillis = System.currentTimeMillis();
        G3.c(dlc.t0, Integer.valueOf(i), new c24(this, currentTimeMillis, (byte) 1));
    }

    public static void G1(qcb qcbVar, float f) {
        qcbVar.setCategoriesShownT(f);
    }

    public static void H1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - bm.M(1.0f);
        if (view instanceof mcb) {
            mcb mcbVar = (mcb) view;
            f = io4.z(1.0f, mcbVar.F, 0.15f, 0.85f) * mcbVar.E;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof mcb) {
            return Math.max(0, getHeight() * (RecyclerView.T(childAt) - 1)) + this.o3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.x3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof mcb) {
                float s = bm.s(f, (getChildCount() - 1) - RecyclerView.T(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((mcb) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean I1() {
        return ye6.e(8200);
    }

    public final void J1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        ncb[] ncbVarArr;
        this.h3 = new ncb[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            ncbVarArr = this.h3;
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
            ncbVarArr[i] = obj;
            i++;
        }
        this.h3 = L1(ncbVarArr);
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
        int M = (bm.M(34.0f) * this.v3) + ((-getScrollToStartWidth()) - Math.max(0, this.p3));
        scrollBy(M, 0);
        post(new x8b((sz3) this, M));
    }

    public final void N1() {
        B0(-getScrollToStartWidth(), 0, f73.h);
    }

    public void O1(int i) {
        boolean z;
        if (this.v3 < 0 && i >= 0) {
            this.B3.e(true, i);
        }
        this.v3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof mcb) {
                int T = RecyclerView.T(childAt);
                mcb mcbVar = (mcb) childAt;
                if (this.v3 == T - 1) {
                    z = true;
                } else {
                    z = false;
                }
                mcbVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void P1(ncb ncbVar) {
        int i;
        if (this.h3 != null) {
            i = 0;
            while (true) {
                ncb[] ncbVarArr = this.h3;
                if (i >= ncbVarArr.length) {
                    break;
                } else if (ncbVarArr[i] == ncbVar) {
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
            ofFloat.addUpdateListener(new daa(this, (byte) 21));
            this.y3.addListener(new hcb(this, (byte) 0));
            this.y3.setInterpolator(f73.h);
            ValueAnimator valueAnimator2 = this.y3;
            ncb[] ncbVarArr = this.h3;
            if (ncbVarArr == null) {
                length = 5;
            } else {
                length = ncbVarArr.length;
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
            View G = G(motionEvent.getX(), motionEvent.getY());
            if (!(G instanceof mcb) || G.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qcb.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.v3;
    }

    public ncb getSelectedCategory() {
        int i;
        ncb[] ncbVarArr = this.h3;
        if (ncbVarArr != null && (i = this.v3) >= 0 && i < ncbVarArr.length) {
            return ncbVarArr[i];
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q1(this.z3, false);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        pz8 pz8Var = this.u3;
        if (pz8Var != null) {
            pz8Var.requestLayout();
        }
    }

    @Override
    public final void p0(int i) {
        boolean z;
        boolean z2;
        xmc xmcVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof mcb) {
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
            xmc xmcVar2 = this.q3;
            if (xmcVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.o3 - this.p3));
                }
                xmcVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (xmcVar = this.q3) != null) {
            xmcVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.o3 - this.p3))));
        }
        if (this.t3 != z) {
            this.t3 = z;
            xmc xmcVar3 = this.r3;
            if (xmcVar3 != null) {
                xmcVar3.a(Boolean.valueOf(z));
            }
            invalidate();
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

    public void setOnCategoryClick(xmc xmcVar) {
        this.w3 = xmcVar;
    }

    public void setOnScrollFully(xmc xmcVar) {
        this.r3 = xmcVar;
    }

    public void setOnScrollIntoOccupiedWidth(xmc xmcVar) {
        this.q3 = xmcVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.g3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.n3.setColor(cyb.u0(cyb.c6, this.o2));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public ncb[] L1(ncb[] ncbVarArr) {
        return ncbVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
