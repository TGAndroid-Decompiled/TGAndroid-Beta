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
public final class lv extends View implements stb {
    public TL_iv.pageBlockEmbedPost E;
    public final gn5 a;
    public final vx b;
    public final ImageReceiver c;
    public final uc0 d;
    public tw e;
    public tw f;
    public tw h;
    public tw n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public lv(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.a = gn5Var;
        this.b = vxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(ul.M(20.0f));
        imageReceiver.i0(ul.M(32.0f), ul.M(8.0f), ul.M(40.0f), ul.M(40.0f));
        this.d = new uc0((nvb) null);
    }

    @Override
    public final void j(ArrayList arrayList) {
        tw twVar = this.f;
        if (twVar != null) {
            arrayList.add(twVar);
        }
        tw twVar2 = this.e;
        if (twVar2 != null) {
            arrayList.add(twVar2);
        }
        tw twVar3 = this.h;
        if (twVar3 != null) {
            arrayList.add(twVar3);
        }
        tw twVar4 = this.n;
        if (twVar4 != null) {
            arrayList.add(twVar4);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.f;
        if (twVar != null) {
            twVar.k(this);
        }
        tw twVar2 = this.e;
        if (twVar2 != null) {
            twVar2.k(this);
        }
        tw twVar3 = this.h;
        if (twVar3 != null) {
            twVar3.k(this);
        }
        tw twVar4 = this.n;
        if (twVar4 != null) {
            twVar4.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.f;
        if (twVar != null) {
            twVar.h(this);
        }
        tw twVar2 = this.e;
        if (twVar2 != null) {
            twVar2.h(this);
        }
        tw twVar3 = this.h;
        if (twVar3 != null) {
            twVar3.h(this);
        }
        tw twVar4 = this.n;
        if (twVar4 != null) {
            twVar4.h(this);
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
            boolean z = pageblockembedpost instanceof mx;
            gn5 gn5Var = this.a;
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
                    float M = ul.M(i2 + 32);
                    if (this.e != null) {
                        f = 10.0f;
                    } else {
                        f = 19.0f;
                    }
                    canvas.translate(M, ul.M(f));
                    o.s(gn5Var, canvas, this, 0);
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
                    canvas.translate(ul.M(i4 + 32), ul.M(29.0f));
                    o.s(gn5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                float M2 = ul.M(18.0f);
                float M3 = ul.M(6.0f);
                float M4 = ul.M(20.0f);
                int i5 = this.y;
                if (this.E.level == 0) {
                    i3 = ul.M(6.0f);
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
                o.s(gn5Var, canvas2, this, i3);
                this.h.d(canvas2, this);
                canvas2.restore();
                i3++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(gn5Var, canvas2, this, i3);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(fg6.M0(2131754862, null));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv.onMeasure(int, int):void");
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
