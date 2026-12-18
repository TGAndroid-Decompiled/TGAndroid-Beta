package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class sv extends View implements j4c {
    public TL_iv.pageBlockEmbedPost H;
    public final bu5 a;
    public final dy b;
    public final ImageReceiver c;
    public final ld0 d;
    public ax e;
    public ax f;
    public ax h;
    public ax n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public sv(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.a = bu5Var;
        this.b = dyVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.p0(cm.M(20.0f));
        imageReceiver.h0(cm.M(32.0f), cm.M(8.0f), cm.M(40.0f), cm.M(40.0f));
        this.d = new ld0((f6c) null);
    }

    @Override
    public final void j(ArrayList arrayList) {
        ax axVar = this.f;
        if (axVar != null) {
            arrayList.add(axVar);
        }
        ax axVar2 = this.e;
        if (axVar2 != null) {
            arrayList.add(axVar2);
        }
        ax axVar3 = this.h;
        if (axVar3 != null) {
            arrayList.add(axVar3);
        }
        ax axVar4 = this.n;
        if (axVar4 != null) {
            arrayList.add(axVar4);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.f;
        if (axVar != null) {
            axVar.k(this);
        }
        ax axVar2 = this.e;
        if (axVar2 != null) {
            axVar2.k(this);
        }
        ax axVar3 = this.h;
        if (axVar3 != null) {
            axVar3.k(this);
        }
        ax axVar4 = this.n;
        if (axVar4 != null) {
            axVar4.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.f;
        if (axVar != null) {
            axVar.h(this);
        }
        ax axVar2 = this.e;
        if (axVar2 != null) {
            axVar2.h(this);
        }
        ax axVar3 = this.h;
        if (axVar3 != null) {
            axVar3.h(this);
        }
        ax axVar4 = this.n;
        if (axVar4 != null) {
            axVar4.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        int i2;
        float f;
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.H;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof tx;
            bu5 bu5Var = this.a;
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
                    float M = cm.M(i2 + 32);
                    if (this.e != null) {
                        f = 10.0f;
                    } else {
                        f = 19.0f;
                    }
                    canvas.translate(M, cm.M(f));
                    o.s(bu5Var, canvas, this, 0);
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
                    canvas.translate(cm.M(i4 + 32), cm.M(29.0f));
                    o.s(bu5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                float M2 = cm.M(18.0f);
                float M3 = cm.M(6.0f);
                float M4 = cm.M(20.0f);
                int i5 = this.y;
                if (this.H.level == 0) {
                    i3 = cm.M(6.0f);
                }
                canvas2 = canvas;
                canvas2.drawRect(M2, M3, M4, i5 - i3, o.v1);
                i3 = i;
            } else {
                canvas2 = canvas;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                o.s(bu5Var, canvas2, this, i3);
                this.h.d(canvas2, this);
                canvas2.restore();
                i3++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(bu5Var, canvas2, this, i3);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(on6.M0(2131754862, null));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sv.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.h, this.s, this.w)) {
            if (!o.i(this.a, this.b, motionEvent, this, this.n, this.s, this.w + this.x) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockEmbedPost pageblockembedpost) {
        this.H = pageblockembedpost;
        requestLayout();
    }
}
