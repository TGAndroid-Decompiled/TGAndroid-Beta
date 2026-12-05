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
public final class gv extends View implements ltb {
    public TL_iv.pageBlockEmbedPost E;
    public final an5 a;
    public final qx b;
    public final ImageReceiver c;
    public final pc0 d;
    public ow e;
    public ow f;
    public ow h;
    public ow n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public gv(Activity activity, an5 an5Var, qx qxVar) {
        super(activity);
        this.a = an5Var;
        this.b = qxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(pl.M(20.0f));
        imageReceiver.i0(pl.M(32.0f), pl.M(8.0f), pl.M(40.0f), pl.M(40.0f));
        this.d = new pc0((hvb) null);
    }

    @Override
    public final void k(ArrayList arrayList) {
        ow owVar = this.f;
        if (owVar != null) {
            arrayList.add(owVar);
        }
        ow owVar2 = this.e;
        if (owVar2 != null) {
            arrayList.add(owVar2);
        }
        ow owVar3 = this.h;
        if (owVar3 != null) {
            arrayList.add(owVar3);
        }
        ow owVar4 = this.n;
        if (owVar4 != null) {
            arrayList.add(owVar4);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.f;
        if (owVar != null) {
            owVar.k(this);
        }
        ow owVar2 = this.e;
        if (owVar2 != null) {
            owVar2.k(this);
        }
        ow owVar3 = this.h;
        if (owVar3 != null) {
            owVar3.k(this);
        }
        ow owVar4 = this.n;
        if (owVar4 != null) {
            owVar4.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.f;
        if (owVar != null) {
            owVar.h(this);
        }
        ow owVar2 = this.e;
        if (owVar2 != null) {
            owVar2.h(this);
        }
        ow owVar3 = this.h;
        if (owVar3 != null) {
            owVar3.h(this);
        }
        ow owVar4 = this.n;
        if (owVar4 != null) {
            owVar4.h(this);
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
            boolean z = pageblockembedpost instanceof hx;
            an5 an5Var = this.a;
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
                    float M = pl.M(i2 + 32);
                    if (this.e != null) {
                        f = 10.0f;
                    } else {
                        f = 19.0f;
                    }
                    canvas.translate(M, pl.M(f));
                    o.s(an5Var, canvas, this, 0);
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
                    canvas.translate(pl.M(i4 + 32), pl.M(29.0f));
                    o.s(an5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                float M2 = pl.M(18.0f);
                float M3 = pl.M(6.0f);
                float M4 = pl.M(20.0f);
                int i5 = this.y;
                if (this.E.level == 0) {
                    i3 = pl.M(6.0f);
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
                o.s(an5Var, canvas2, this, i3);
                this.h.d(canvas2, this);
                canvas2.restore();
                i3++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(an5Var, canvas2, this, i3);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ag6.M0(2131754862, null));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gv.onMeasure(int, int):void");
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
