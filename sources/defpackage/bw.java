package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.l;
public final class bw extends View implements zse {
    public qkc H;
    public final gm5 a;
    public final iy b;
    public final ImageReceiver c;
    public final nd0 d;
    public gx e;
    public gx f;
    public gx h;
    public gx n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public bw(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.a = gm5Var;
        this.b = iyVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.o0(pm.M(20.0f));
        imageReceiver.g0(pm.M(32.0f), pm.M(8.0f), pm.M(40.0f), pm.M(40.0f));
        this.d = new nd0((wue) null);
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.f;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.e;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
        gx gxVar3 = this.h;
        if (gxVar3 != null) {
            arrayList.add(gxVar3);
        }
        gx gxVar4 = this.n;
        if (gxVar4 != null) {
            arrayList.add(gxVar4);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.f;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.e;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
        gx gxVar3 = this.h;
        if (gxVar3 != null) {
            gxVar3.k(this);
        }
        gx gxVar4 = this.n;
        if (gxVar4 != null) {
            gxVar4.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.f;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.e;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
        gx gxVar3 = this.h;
        if (gxVar3 != null) {
            gxVar3.h(this);
        }
        gx gxVar4 = this.n;
        if (gxVar4 != null) {
            gxVar4.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        int i2;
        float f;
        qkc qkcVar = this.H;
        if (qkcVar != null) {
            boolean z = qkcVar instanceof yx;
            gm5 gm5Var = this.a;
            int i3 = 0;
            if (!z) {
                if (this.r) {
                    this.c.g(canvas);
                }
                int i4 = 54;
                if (this.f != null) {
                    canvas.save();
                    if (this.r) {
                        i2 = 54;
                    } else {
                        i2 = 0;
                    }
                    float M = pm.M(i2 + 32);
                    if (this.e != null) {
                        f = 10.0f;
                    } else {
                        f = 19.0f;
                    }
                    canvas.translate(M, pm.M(f));
                    l.s(gm5Var, canvas, this, 0);
                    this.f.d(canvas, this);
                    canvas.restore();
                    i = 1;
                } else {
                    i = 0;
                }
                if (this.e != null) {
                    canvas.save();
                    if (!this.r) {
                        i4 = 0;
                    }
                    canvas.translate(pm.M(i4 + 32), pm.M(29.0f));
                    l.s(gm5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                float M2 = pm.M(18.0f);
                float M3 = pm.M(6.0f);
                float M4 = pm.M(20.0f);
                int i5 = this.y;
                if (this.H.level == 0) {
                    i3 = pm.M(6.0f);
                }
                canvas2 = canvas;
                canvas2.drawRect(M2, M3, M4, i5 - i3, l.v1);
                i3 = i;
            } else {
                canvas2 = canvas;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                l.s(gm5Var, canvas2, this, i3);
                this.h.d(canvas2, this);
                canvas2.restore();
                i3++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                l.s(gm5Var, canvas2, this, i3);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(rf6.M0(2131754862, null));
        if (this.f != null) {
            sb.append(", ");
            sb.append(this.f.d.getText());
        }
        if (this.e != null) {
            sb.append(", ");
            sb.append(this.e.d.getText());
        }
        if (this.h != null) {
            sb.append(", ");
            sb.append(this.h.d.getText());
        }
        if (this.n != null) {
            sb.append(", ");
            sb.append(this.n.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override
    public final void onMeasure(int r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!l.i(this.a, this.b, motionEvent, this, this.h, this.s, this.w)) {
            if (!l.i(this.a, this.b, motionEvent, this, this.n, this.s, this.w + this.x) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void setBlock(qkc qkcVar) {
        this.H = qkcVar;
        requestLayout();
    }
}
