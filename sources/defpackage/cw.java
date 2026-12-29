package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;
public final class cw extends View implements xje {
    public TL_iv.pageBlockEmbedPost H;
    public final mp5 a;
    public final my b;
    public final ImageReceiver c;
    public final sd0 d;
    public kx e;
    public kx f;
    public kx h;
    public kx n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public cw(Activity activity, mp5 mp5Var, my myVar) {
        super(activity);
        this.a = mp5Var;
        this.b = myVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.o0(nm.M(20.0f));
        imageReceiver.g0(nm.M(32.0f), nm.M(8.0f), nm.M(40.0f), nm.M(40.0f));
        this.d = new sd0((ule) null);
    }

    @Override
    public final void h(ArrayList arrayList) {
        kx kxVar = this.f;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.e;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
        kx kxVar3 = this.h;
        if (kxVar3 != null) {
            arrayList.add(kxVar3);
        }
        kx kxVar4 = this.n;
        if (kxVar4 != null) {
            arrayList.add(kxVar4);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.f;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.e;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
        kx kxVar3 = this.h;
        if (kxVar3 != null) {
            kxVar3.k(this);
        }
        kx kxVar4 = this.n;
        if (kxVar4 != null) {
            kxVar4.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.f;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.e;
        if (kxVar2 != null) {
            kxVar2.h(this);
        }
        kx kxVar3 = this.h;
        if (kxVar3 != null) {
            kxVar3.h(this);
        }
        kx kxVar4 = this.n;
        if (kxVar4 != null) {
            kxVar4.h(this);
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
            boolean z = pageblockembedpost instanceof dy;
            mp5 mp5Var = this.a;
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
                    float M = nm.M(i2 + 32);
                    if (this.e != null) {
                        f = 10.0f;
                    } else {
                        f = 19.0f;
                    }
                    canvas.translate(M, nm.M(f));
                    l.s(mp5Var, canvas, this, 0);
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
                    canvas.translate(nm.M(i4 + 32), nm.M(29.0f));
                    l.s(mp5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                float M2 = nm.M(18.0f);
                float M3 = nm.M(6.0f);
                float M4 = nm.M(20.0f);
                int i5 = this.y;
                if (this.H.level == 0) {
                    i3 = nm.M(6.0f);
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
                l.s(mp5Var, canvas2, this, i3);
                this.h.d(canvas2, this);
                canvas2.restore();
                i3++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                l.s(mp5Var, canvas2, this, i3);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(fj6.M0(2131754862, null));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw.onMeasure(int, int):void");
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

    public void setBlock(TL_iv.pageBlockEmbedPost pageblockembedpost) {
        this.H = pageblockembedpost;
        requestLayout();
    }
}
