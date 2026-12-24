package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class d7b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final b7b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final zv1 a;
    public rg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final gn s;
    public final io w;
    public boolean x;
    public final c7b y;

    public d7b(zv1 zv1Var) {
        super(zv1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new gn(this, 0L, 420L, a73.h);
        io ioVar = new io(false, false, false);
        this.w = ioVar;
        this.K = new ArrayList();
        this.L = new int[]{2131624218, 2131624219, 2131624220, 2131624221, 2131624222};
        this.a = zv1Var;
        ioVar.setCallback(this);
        ioVar.r(false, true);
        ioVar.w(bm.M(40.0f));
        ioVar.x(bm.r1("fonts/num.otf"));
        ioVar.s(bm.M(12.0f), bm.M(3.5f), 0);
        ioVar.N = bm.q.x;
        ioVar.u(-1);
        ioVar.b = 17;
        this.I = new b7b(this, (byte) 0);
        this.y = new c7b(this, zv1Var, (byte) 0);
    }

    private fc7 getMessageObject() {
        rg0 rg0Var = this.b;
        if (rg0Var instanceof yd2) {
            return ((yd2) rg0Var).getPrimaryMessageObject();
        }
        if (rg0Var instanceof im1) {
            return ((im1) rg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            fc7 messageObject = getMessageObject();
            zv1 zv1Var = this.a;
            a9b v = a9b.v(zv1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                y8b y8bVar = a9b.v(zv1Var.getCurrentAccount(), false).B;
                if (y8bVar != null) {
                    y8bVar.a();
                }
                long a = zv1Var.a();
                if (a >= 0) {
                    str = moc.l(zv1Var.getMessagesController().Z1(Long.valueOf(a)));
                } else {
                    TLRPC.Chat M0 = zv1Var.getMessagesController().M0(Long.valueOf(-a));
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                }
                new uab(zv1Var.getParentActivity(), zv1Var.getResourceProvider(), B, 5, str, new zb9(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, b7b b7bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new bca(this, (byte) 17));
        this.F.addListener(new ko4(this, f, b7bVar, (byte) 4));
        this.F.setInterpolator(a73.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        bm.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new b7b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.J) {
            fc7 messageObject = getMessageObject();
            wf9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                zv1 zv1Var = this.a;
                a9b v = a9b.v(zv1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.K;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((cd9) arrayList.remove(0)).y(true);
                }
                cid cidVar = Utilities.c;
                int[] iArr = this.L;
                cd9 cd9Var = new cd9(iArr[cidVar.nextInt(iArr.length)], bm.M(70.0f), bm.M(70.0f));
                cd9Var.N(this);
                cd9Var.F(true);
                cd9Var.G(0);
                cd9Var.start();
                arrayList.add(cd9Var);
                invalidate();
                tf9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.q();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    a9b.v(zv1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                io ioVar = this.w;
                ioVar.a();
                ioVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                b7b b7bVar = this.I;
                bm.r(b7bVar);
                bm.h3(b7bVar, 1500L);
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - this.G;
                int i = (j > 100L ? 1 : (j == 100L ? 0 : -1));
                float f3 = this.H;
                if (i < 0) {
                    this.H = f3 + 0.5f;
                    return;
                }
                this.H = Utilities.i(1.0f - (((float) (j - 100)) / 200.0f), 1.0f, 0.0f) * f3;
                int measuredWidth = getMeasuredWidth();
                int[] iArr2 = this.e;
                if (measuredWidth == 0 && zv1Var.getLayoutContainer() != null) {
                    zv1Var.getLayoutContainer().getLocationInWindow(iArr2);
                } else {
                    getLocationInWindow(iArr2);
                }
                LaunchActivity.b0(iArr2[0] + f, iArr2[1] + f2, Utilities.i(this.H, 0.9f, 0.3f));
                this.H = 0.0f;
                this.G = currentTimeMillis;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float M;
        int i2;
        ?? r20;
        ?? r19;
        float f;
        float f2;
        Integer num;
        float f3;
        float f4;
        float f5;
        int i3;
        rg0 rg0Var = this.b;
        if (rg0Var instanceof yd2) {
            if (!((yd2) rg0Var).O0) {
                return;
            }
        } else if ((rg0Var instanceof im1) && !((im1) rg0Var).p0) {
            return;
        }
        fc7 messageObject = getMessageObject();
        if (messageObject != null) {
            i = messageObject.i1();
        } else {
            i = 0;
        }
        if (i != this.c) {
            setMessageCell(null);
            return;
        }
        wf9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float V1 = bm.V1(1.0f, 1.8f, this.E);
        zv1 zv1Var = this.a;
        float y = zv1Var.B0.getY();
        if ((zv1Var.za == null || (zv1Var.va && !zv1Var.wa)) && !zv1Var.tb) {
            M = (zv1Var.T9 - zv1Var.V9) - bm.M(4.0f);
        } else {
            M = 0.0f;
        }
        float f6 = y + M;
        int bottom = zv1Var.fragmentView.getBottom() - zv1Var.B0.getBottom();
        if ((zv1Var.za == null || (zv1Var.va && !zv1Var.wa)) && !zv1Var.tb) {
            i2 = zv1Var.fb;
        } else {
            i2 = 0;
        }
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.E) * f6, getWidth(), j47.z(1.0f, this.E, bottom + i2, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        rg0 rg0Var2 = this.b;
        int[] iArr2 = this.d;
        rg0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) zv1Var.db);
        canvas.save();
        tf9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF = this.f;
        if (l != null) {
            int i4 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            f = 12.0f;
            float f7 = i4;
            f2 = 2.0f;
            float f8 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            r19 = 1;
            rectF.set(f7, f8, i4 + l.z, i3 + l.A);
            bm.i3(rectF, V1, (l.z * 0.1f) + f7, (l.A / 2.0f) + f8);
            Paint paint = this.n;
            paint.setColor(0);
            r20 = 0;
            paint.setShadowLayer(bm.M(12.0f), 0.0f, bm.M(3.0f), p0c.p1(this.E, 1426063360));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            canvas.scale(V1, V1, (l.z * 0.1f) + f7, (l.A / 2.0f) + f8);
            num = Integer.valueOf(l.q.hashCode());
        } else {
            r20 = 0;
            r19 = 1;
            f = 12.0f;
            f2 = 2.0f;
            num = null;
        }
        canvas.translate(iArr2[r20] - iArr[r20], this.b.getPaddingTop() + (iArr2[r19] - iArr[r19]));
        rg0 rg0Var3 = this.b;
        if (rg0Var3 instanceof yd2) {
            yd2 yd2Var = (yd2) rg0Var3;
            yd2Var.setScrimReaction(null);
            yd2Var.q1(canvas, 1.0f, num);
            yd2Var.r1(canvas);
            yd2Var.setScrimReaction(num);
        } else if (rg0Var3 instanceof im1) {
            im1 im1Var = (im1) rg0Var3;
            im1Var.setScrimReaction(null);
            boolean z = r19;
            im1Var.M(canvas, z, r20, num);
            im1Var.M(canvas, z, z, null);
            im1Var.setScrimReaction(num);
        }
        canvas.restore();
        canvas.restore();
        if (l != null) {
            RectF rectF2 = this.h;
            rectF2.set(rectF);
            rectF2.inset(-bm.M(42.0f), -bm.M(42.0f));
            int M2 = (int) (bm.M(90.0f) * V1);
            int i5 = 0;
            while (true) {
                ArrayList arrayList = this.K;
                if (i5 >= arrayList.size()) {
                    break;
                }
                cd9 cd9Var = (cd9) arrayList.get(i5);
                if (cd9Var.b0 >= cd9Var.e[0]) {
                    arrayList.remove(i5);
                    i5--;
                } else {
                    float f9 = M2 / f2;
                    cd9Var.setBounds((int) (((bm.M(15.0f) * V1) + rectF.left) - f9), (int) (rectF.centerY() - f9), (int) xu2.f(bm.M(15.0f), V1, rectF.left, f9), (int) (rectF.centerY() + f9));
                    cd9Var.setAlpha((int) (this.E * 255.0f));
                    cd9Var.draw(canvas);
                }
                i5++;
            }
            float centerX = rectF.centerX();
            float M3 = rectF.top - bm.M(36.0f);
            canvas.save();
            float e = this.s.e(this.r);
            if (this.r) {
                f4 = bm.M(60.0f);
                f3 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = -bm.M(30.0f);
            }
            canvas.translate(0.0f, (f3 - e) * f4);
            if (this.r) {
                f5 = 1.8f;
            } else {
                f5 = 1.3f;
            }
            float V12 = bm.V1(f5, f3, e);
            canvas.scale(V12, V12, centerX, M3);
            io ioVar = this.w;
            ioVar.C = (int) (255.0f * e);
            ioVar.s(bm.M(f), bm.M(3.5f), p0c.p1(e, -1442840576));
            ioVar.o(centerX - bm.M(100.0f), rectF.top - bm.M(48.0f), centerX + bm.M(100.0f), rectF.top - bm.M(24.0f));
            ioVar.draw(canvas);
            canvas.restore();
        }
        if (!this.r) {
            a();
        }
        invalidate();
    }

    public wf9 getReactionsLayoutInBubble() {
        rg0 rg0Var = this.b;
        if (rg0Var instanceof yd2) {
            return ((yd2) rg0Var).O;
        }
        if (rg0Var instanceof im1) {
            return ((im1) rg0Var).a0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wf9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        c7b c7bVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                tf9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                bm.r(c7bVar);
                bm.h3(c7bVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            tf9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            bm.r(c7bVar);
        }
        return this.x;
    }

    public void setMessageCell(rg0 rg0Var) {
        int i1;
        rg0 rg0Var2 = this.b;
        if (rg0Var2 == rg0Var) {
            return;
        }
        if (rg0Var2 instanceof yd2) {
            ((yd2) rg0Var2).setScrimReaction(null);
            ((yd2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (rg0Var2 instanceof im1) {
            ((im1) rg0Var2).setScrimReaction(null);
            ((im1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = rg0Var;
        if (getMessageObject() == null) {
            i1 = 0;
        } else {
            i1 = getMessageObject().i1();
        }
        this.c = i1;
        rg0 rg0Var3 = this.b;
        if (rg0Var3 instanceof yd2) {
            rg0Var3.invalidate();
            ((yd2) this.b).setInvalidateListener(new b7b(this, (byte) 1));
        } else if (rg0Var3 instanceof im1) {
            rg0Var3.invalidate();
            ((im1) this.b).setInvalidateListener(new b7b(this, (byte) 1));
        }
        invalidate();
    }
}
