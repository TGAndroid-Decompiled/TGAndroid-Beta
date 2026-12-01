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
public final class su extends View implements drb {
    public TL_iv.pageBlockEmbedPost E;
    public final yl5 a;
    public final cx b;
    public final ImageReceiver c;
    public final bc0 d;
    public aw e;
    public aw f;
    public aw h;
    public aw n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public su(Activity activity, yl5 yl5Var, cx cxVar) {
        super(activity);
        this.a = yl5Var;
        this.b = cxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(gl.M(20.0f));
        imageReceiver.i0(gl.M(32.0f), gl.M(8.0f), gl.M(40.0f), gl.M(40.0f));
        this.d = new bc0((ysb) null);
    }

    @Override
    public final void k(ArrayList arrayList) {
        aw awVar = this.f;
        if (awVar != null) {
            arrayList.add(awVar);
        }
        aw awVar2 = this.e;
        if (awVar2 != null) {
            arrayList.add(awVar2);
        }
        aw awVar3 = this.h;
        if (awVar3 != null) {
            arrayList.add(awVar3);
        }
        aw awVar4 = this.n;
        if (awVar4 != null) {
            arrayList.add(awVar4);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.f;
        if (awVar != null) {
            awVar.k(this);
        }
        aw awVar2 = this.e;
        if (awVar2 != null) {
            awVar2.k(this);
        }
        aw awVar3 = this.h;
        if (awVar3 != null) {
            awVar3.k(this);
        }
        aw awVar4 = this.n;
        if (awVar4 != null) {
            awVar4.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.f;
        if (awVar != null) {
            awVar.h(this);
        }
        aw awVar2 = this.e;
        if (awVar2 != null) {
            awVar2.h(this);
        }
        aw awVar3 = this.h;
        if (awVar3 != null) {
            awVar3.h(this);
        }
        aw awVar4 = this.n;
        if (awVar4 != null) {
            awVar4.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        int i2;
        float f;
        TL_iv.pageBlockEmbedPost pageblockembedpost = this.E;
        if (pageblockembedpost != null) {
            boolean z = pageblockembedpost instanceof tw;
            yl5 yl5Var = this.a;
            int i3 = 0;
            if (!z) {
                if (this.r) {
                    this.c.h(canvas, null);
                }
                int i4 = 54;
                if (this.f != null) {
                    canvas.save();
                    if (this.r) {
                        i2 = 54;
                    } else {
                        i2 = 0;
                    }
                    float M = gl.M(i2 + 32);
                    if (this.e != null) {
                        f = 10.0f;
                    } else {
                        f = 19.0f;
                    }
                    canvas.translate(M, gl.M(f));
                    o.s(yl5Var, canvas, this, 0);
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
                    canvas.translate(gl.M(i4 + 32), gl.M(29.0f));
                    o.s(yl5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                float M2 = gl.M(18.0f);
                float M3 = gl.M(6.0f);
                float M4 = gl.M(20.0f);
                int i5 = this.y;
                if (this.E.level == 0) {
                    i3 = gl.M(6.0f);
                }
                canvas2 = canvas;
                canvas2.drawRect(M2, M3, M4, i5 - i3, o.s1);
                i3 = i;
            } else {
                canvas2 = canvas;
            }
            if (this.h != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w);
                o.s(yl5Var, canvas2, this, i3);
                this.h.d(canvas2, this);
                canvas2.restore();
                i3++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(yl5Var, canvas2, this, i3);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ve6.M0(2131754862, null));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.su.onMeasure(int, int):void");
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
        this.E = pageblockembedpost;
        requestLayout();
    }
}
