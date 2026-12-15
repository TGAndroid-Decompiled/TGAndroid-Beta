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
public final class qv extends View implements iwb {
    public TL_iv.pageBlockEmbedPost E;
    public final jp5 a;
    public final ay b;
    public final ImageReceiver c;
    public final ad0 d;
    public yw e;
    public yw f;
    public yw h;
    public yw n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public qv(Activity activity, jp5 jp5Var, ay ayVar) {
        super(activity);
        this.a = jp5Var;
        this.b = ayVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(bm.M(20.0f));
        imageReceiver.i0(bm.M(32.0f), bm.M(8.0f), bm.M(40.0f), bm.M(40.0f));
        this.d = new ad0((cyb) null);
    }

    @Override
    public final void j(ArrayList arrayList) {
        yw ywVar = this.f;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
        yw ywVar2 = this.e;
        if (ywVar2 != null) {
            arrayList.add(ywVar2);
        }
        yw ywVar3 = this.h;
        if (ywVar3 != null) {
            arrayList.add(ywVar3);
        }
        yw ywVar4 = this.n;
        if (ywVar4 != null) {
            arrayList.add(ywVar4);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.f;
        if (ywVar != null) {
            ywVar.k(this);
        }
        yw ywVar2 = this.e;
        if (ywVar2 != null) {
            ywVar2.k(this);
        }
        yw ywVar3 = this.h;
        if (ywVar3 != null) {
            ywVar3.k(this);
        }
        yw ywVar4 = this.n;
        if (ywVar4 != null) {
            ywVar4.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.f;
        if (ywVar != null) {
            ywVar.h(this);
        }
        yw ywVar2 = this.e;
        if (ywVar2 != null) {
            ywVar2.h(this);
        }
        yw ywVar3 = this.h;
        if (ywVar3 != null) {
            ywVar3.h(this);
        }
        yw ywVar4 = this.n;
        if (ywVar4 != null) {
            ywVar4.h(this);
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
            boolean z = pageblockembedpost instanceof rx;
            jp5 jp5Var = this.a;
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
                    float M = bm.M(i2 + 32);
                    if (this.e != null) {
                        f = 10.0f;
                    } else {
                        f = 19.0f;
                    }
                    canvas.translate(M, bm.M(f));
                    o.s(jp5Var, canvas, this, 0);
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
                    canvas.translate(bm.M(i4 + 32), bm.M(29.0f));
                    o.s(jp5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                float M2 = bm.M(18.0f);
                float M3 = bm.M(6.0f);
                float M4 = bm.M(20.0f);
                int i5 = this.y;
                if (this.E.level == 0) {
                    i3 = bm.M(6.0f);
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
                o.s(jp5Var, canvas2, this, i3);
                this.h.d(canvas2, this);
                canvas2.restore();
                i3++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(jp5Var, canvas2, this, i3);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ki6.M0(2131754862, null));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv.onMeasure(int, int):void");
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
