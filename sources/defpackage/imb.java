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
public abstract class imb extends uo9 implements e8c {
    public static final gmb I3 = new fa1();
    public static final hmb J3 = new fa1();
    public ValueAnimator A3;
    public boolean B3;
    public final io C3;
    public final io D3;
    public final RectF E3;
    public final RectF F3;
    public final RectF G3;
    public boolean H3;
    public float i3;
    public fmb[] j3;
    public final amb k3;
    public final io l3;
    public Drawable m3;
    public Drawable n3;
    public Paint o3;
    public final Paint p3;
    public int q3;
    public int r3;
    public kyc s3;
    public kyc t3;
    public boolean u3;
    public boolean v3;
    public x79 w3;
    public int x3;
    public kyc y3;
    public float z3;

    public imb(int i, h8c h8cVar, Context context) {
        super(context, h8cVar);
        this.i3 = 6.5f;
        this.j3 = null;
        m93 m93Var = m93.h;
        this.l3 = new io(360L, this, m93Var);
        Paint paint = new Paint(1);
        this.p3 = paint;
        this.x3 = -1;
        this.z3 = 0.0f;
        this.B3 = true;
        this.C3 = new io(350L, this, m93Var);
        this.D3 = new io(350L, this, m93Var);
        this.E3 = new RectF();
        this.F3 = new RectF();
        this.G3 = new RectF();
        setPadding(0, 0, cn.M(2.0f), 0);
        amb ambVar = new amb(this);
        this.k3 = ambVar;
        setAdapter(ambVar);
        di6 di6Var = new di6();
        setLayoutManager(di6Var);
        di6Var.i1(0);
        setSelectorRadius(cn.M(15.0f));
        setSelectorType(1);
        int i2 = l8c.c6;
        n9c.l(this, 20, i2, h8cVar);
        paint.setColor(l8c.u0(i2, this.r2));
        setWillNotDraw(false);
        setOnItemClickListener(new ng9(this, (byte) 18));
        long currentTimeMillis = System.currentTimeMillis();
        I3.c(hwc.w0, Integer.valueOf(i), new f64(this, currentTimeMillis, (byte) 1));
    }

    public static void H1(imb imbVar, float f) {
        imbVar.setCategoriesShownT(f);
    }

    public static void I1(View view, RectF rectF) {
        float left = (view.getLeft() + view.getRight()) / 2.0f;
        float top = (view.getTop() + view.getBottom()) / 2.0f;
        float f = 1.0f;
        float width = (view.getWidth() / 2.0f) - cn.M(1.0f);
        if (view instanceof emb) {
            emb embVar = (emb) view;
            f = rl4.z(1.0f, embVar.I, 0.15f, 0.85f) * embVar.H;
        }
        float f2 = width * f;
        rectF.set(left - f2, top - f2, left + f2, top + f2);
    }

    private int getScrollToStartWidth() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt instanceof emb) {
            return Math.max(0, getHeight() * (RecyclerView.U(childAt) - 1)) + this.q3 + (-childAt.getLeft());
        }
        return -childAt.getLeft();
    }

    public void setCategoriesShownT(float f) {
        this.z3 = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof emb) {
                float s = cn.s(f, (getChildCount() - 1) - RecyclerView.U(childAt), getChildCount() - 1, 3.0f);
                if (s > 0.0f && childAt.getAlpha() <= 0.0f) {
                    ((emb) childAt).j();
                }
                childAt.setAlpha(s);
                childAt.setScaleX(s);
                childAt.setScaleY(s);
            }
        }
        invalidate();
    }

    public boolean J1() {
        return ol6.e(8200);
    }

    public final void K1(TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups, long j) {
        fmb[] fmbVarArr;
        this.j3 = new fmb[tL_messages_emojiGroups.groups.size()];
        boolean z = false;
        int i = 0;
        while (true) {
            int size = tL_messages_emojiGroups.groups.size();
            fmbVarArr = this.j3;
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
            fmbVarArr[i] = obj;
            i++;
        }
        this.j3 = M1(fmbVarArr);
        this.k3.f();
        setCategoriesShownT(0.0f);
        boolean z2 = this.B3;
        if (System.currentTimeMillis() - j > 16) {
            z = true;
        }
        R1(z2, z);
    }

    public final void L1(ValueAnimator valueAnimator) {
        setCategoriesShownT(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void N1() {
        int M = (cn.M(34.0f) * this.x3) + ((-getScrollToStartWidth()) - Math.max(0, this.r3));
        scrollBy(M, 0);
        post(new adb((v34) this, M));
    }

    public final void O1() {
        C0(-getScrollToStartWidth(), 0, m93.h);
    }

    public void P1(int i) {
        boolean z;
        if (this.x3 < 0 && i >= 0) {
            this.D3.f(true, i);
        }
        this.x3 = i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof emb) {
                int U = RecyclerView.U(childAt);
                emb embVar = (emb) childAt;
                if (this.x3 == U - 1) {
                    z = true;
                } else {
                    z = false;
                }
                embVar.l(z, true);
            }
        }
        invalidate();
    }

    public final void Q1(fmb fmbVar) {
        int i;
        if (this.j3 != null) {
            i = 0;
            while (true) {
                fmb[] fmbVarArr = this.j3;
                if (i >= fmbVarArr.length) {
                    break;
                } else if (fmbVarArr[i] == fmbVar) {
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
            ofFloat.addUpdateListener(new mia(this, (byte) 23));
            this.A3.addListener(new qib(this, (byte) 2));
            this.A3.setInterpolator(m93.h);
            ValueAnimator valueAnimator2 = this.A3;
            fmb[] fmbVarArr = this.j3;
            if (fmbVarArr == null) {
                length = 5;
            } else {
                length = fmbVarArr.length;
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
            if (!(H instanceof emb) || H.getAlpha() < 0.5f) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void draw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.imb.draw(android.graphics.Canvas):void");
    }

    public int getCategoryIndex() {
        return this.x3;
    }

    public fmb getSelectedCategory() {
        int i;
        fmb[] fmbVarArr = this.j3;
        if (fmbVarArr != null && (i = this.x3) >= 0 && i < fmbVarArr.length) {
            return fmbVarArr[i];
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        R1(this.B3, false);
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        x79 x79Var = this.w3;
        if (x79Var != null) {
            x79Var.requestLayout();
        }
    }

    @Override
    public final void q0(int i) {
        boolean z;
        boolean z2;
        kyc kycVar;
        int i2 = 0;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            z2 = true;
            if (childAt instanceof emb) {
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
            kyc kycVar2 = this.s3;
            if (kycVar2 != null) {
                if (z2) {
                    i2 = Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3));
                }
                kycVar2.a(Integer.valueOf(i2));
            }
            invalidate();
        } else if (z3 && (kycVar = this.s3) != null) {
            kycVar.a(Integer.valueOf(Math.max(0, getScrollToStartWidth() - (this.q3 - this.r3))));
        }
        if (this.v3 != z) {
            this.v3 = z;
            kyc kycVar3 = this.t3;
            if (kycVar3 != null) {
                kycVar3.a(Boolean.valueOf(z));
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

    public void setOnCategoryClick(kyc kycVar) {
        this.y3 = kycVar;
    }

    public void setOnScrollFully(kyc kycVar) {
        this.t3 = kycVar;
    }

    public void setOnScrollIntoOccupiedWidth(kyc kycVar) {
        this.s3 = kycVar;
    }

    public void setShownButtonsAtStart(float f) {
        this.i3 = f;
    }

    @Override
    public final void updateColors() {
        try {
            this.p3.setColor(l8c.u0(l8c.c6, this.r2));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public fmb[] M1(fmb[] fmbVarArr) {
        return fmbVarArr;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
