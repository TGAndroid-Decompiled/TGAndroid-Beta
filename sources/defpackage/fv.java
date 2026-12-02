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
public final class fv extends View implements yrb {
    public TL_iv.pageBlockEmbedPost E;
    public final sm5 a;
    public final px b;
    public final ImageReceiver c;
    public final oc0 d;
    public nw e;
    public nw f;
    public nw h;
    public nw n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public fv(Activity activity, sm5 sm5Var, px pxVar) {
        super(activity);
        this.a = sm5Var;
        this.b = pxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(ol.M(20.0f));
        imageReceiver.i0(ol.M(32.0f), ol.M(8.0f), ol.M(40.0f), ol.M(40.0f));
        this.d = new oc0((stb) null);
    }

    @Override
    public final void k(ArrayList arrayList) {
        nw nwVar = this.f;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
        nw nwVar2 = this.e;
        if (nwVar2 != null) {
            arrayList.add(nwVar2);
        }
        nw nwVar3 = this.h;
        if (nwVar3 != null) {
            arrayList.add(nwVar3);
        }
        nw nwVar4 = this.n;
        if (nwVar4 != null) {
            arrayList.add(nwVar4);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.f;
        if (nwVar != null) {
            nwVar.k(this);
        }
        nw nwVar2 = this.e;
        if (nwVar2 != null) {
            nwVar2.k(this);
        }
        nw nwVar3 = this.h;
        if (nwVar3 != null) {
            nwVar3.k(this);
        }
        nw nwVar4 = this.n;
        if (nwVar4 != null) {
            nwVar4.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.f;
        if (nwVar != null) {
            nwVar.h(this);
        }
        nw nwVar2 = this.e;
        if (nwVar2 != null) {
            nwVar2.h(this);
        }
        nw nwVar3 = this.h;
        if (nwVar3 != null) {
            nwVar3.h(this);
        }
        nw nwVar4 = this.n;
        if (nwVar4 != null) {
            nwVar4.h(this);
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
            boolean z = pageblockembedpost instanceof gx;
            sm5 sm5Var = this.a;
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
                    float M = ol.M(i2 + 32);
                    if (this.e != null) {
                        f = 10.0f;
                    } else {
                        f = 19.0f;
                    }
                    canvas.translate(M, ol.M(f));
                    o.s(sm5Var, canvas, this, 0);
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
                    canvas.translate(ol.M(i4 + 32), ol.M(29.0f));
                    o.s(sm5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                float M2 = ol.M(18.0f);
                float M3 = ol.M(6.0f);
                float M4 = ol.M(20.0f);
                int i5 = this.y;
                if (this.E.level == 0) {
                    i3 = ol.M(6.0f);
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
                o.s(sm5Var, canvas2, this, i3);
                this.h.d(canvas2, this);
                canvas2.restore();
                i3++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(sm5Var, canvas2, this, i3);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(pf6.M0(2131754862, null));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fv.onMeasure(int, int):void");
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
