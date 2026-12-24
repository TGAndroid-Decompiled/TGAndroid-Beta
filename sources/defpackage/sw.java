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
public final class sw extends View implements l6c {
    public TL_iv.pageBlockEmbedPost H;
    public final iv5 a;
    public final dz b;
    public final ImageReceiver c;
    public final le0 d;
    public ay e;
    public ay f;
    public ay h;
    public ay n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public sw(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.a = iv5Var;
        this.b = dzVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.p0(cn.M(20.0f));
        imageReceiver.h0(cn.M(32.0f), cn.M(8.0f), cn.M(40.0f), cn.M(40.0f));
        this.d = new le0((h8c) null);
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.f;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.e;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
        ay ayVar3 = this.h;
        if (ayVar3 != null) {
            arrayList.add(ayVar3);
        }
        ay ayVar4 = this.n;
        if (ayVar4 != null) {
            arrayList.add(ayVar4);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.f;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.e;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
        ay ayVar3 = this.h;
        if (ayVar3 != null) {
            ayVar3.k(this);
        }
        ay ayVar4 = this.n;
        if (ayVar4 != null) {
            ayVar4.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.f;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.e;
        if (ayVar2 != null) {
            ayVar2.h(this);
        }
        ay ayVar3 = this.h;
        if (ayVar3 != null) {
            ayVar3.h(this);
        }
        ay ayVar4 = this.n;
        if (ayVar4 != null) {
            ayVar4.h(this);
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
            boolean z = pageblockembedpost instanceof uy;
            iv5 iv5Var = this.a;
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
                    float M = cn.M(i2 + 32);
                    if (this.e != null) {
                        f = 10.0f;
                    } else {
                        f = 19.0f;
                    }
                    canvas.translate(M, cn.M(f));
                    o.s(iv5Var, canvas, this, 0);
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
                    canvas.translate(cn.M(i4 + 32), cn.M(29.0f));
                    o.s(iv5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                float M2 = cn.M(18.0f);
                float M3 = cn.M(6.0f);
                float M4 = cn.M(20.0f);
                int i5 = this.y;
                if (this.H.level == 0) {
                    i3 = cn.M(6.0f);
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
                o.s(iv5Var, canvas2, this, i3);
                this.h.d(canvas2, this);
                canvas2.restore();
                i3++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(iv5Var, canvas2, this, i3);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(xo6.M0(2131754862, null));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw.onMeasure(int, int):void");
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
