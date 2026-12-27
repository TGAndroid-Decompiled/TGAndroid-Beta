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
public final class qw extends View implements ppd {
    public TL_iv.pageBlockEmbedPost H;
    public final zu5 a;
    public final bz b;
    public final ImageReceiver c;
    public final je0 d;
    public yx e;
    public yx f;
    public yx h;
    public yx n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public qw(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.a = zu5Var;
        this.b = bzVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.p0(an.M(20.0f));
        imageReceiver.h0(an.M(32.0f), an.M(8.0f), an.M(40.0f), an.M(40.0f));
        this.d = new je0((krd) null);
    }

    @Override
    public final void g(ArrayList arrayList) {
        yx yxVar = this.f;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
        yx yxVar2 = this.e;
        if (yxVar2 != null) {
            arrayList.add(yxVar2);
        }
        yx yxVar3 = this.h;
        if (yxVar3 != null) {
            arrayList.add(yxVar3);
        }
        yx yxVar4 = this.n;
        if (yxVar4 != null) {
            arrayList.add(yxVar4);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.f;
        if (yxVar != null) {
            yxVar.k(this);
        }
        yx yxVar2 = this.e;
        if (yxVar2 != null) {
            yxVar2.k(this);
        }
        yx yxVar3 = this.h;
        if (yxVar3 != null) {
            yxVar3.k(this);
        }
        yx yxVar4 = this.n;
        if (yxVar4 != null) {
            yxVar4.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.f;
        if (yxVar != null) {
            yxVar.h(this);
        }
        yx yxVar2 = this.e;
        if (yxVar2 != null) {
            yxVar2.h(this);
        }
        yx yxVar3 = this.h;
        if (yxVar3 != null) {
            yxVar3.h(this);
        }
        yx yxVar4 = this.n;
        if (yxVar4 != null) {
            yxVar4.h(this);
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
            boolean z = pageblockembedpost instanceof sy;
            zu5 zu5Var = this.a;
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
                    float M = an.M(i2 + 32);
                    if (this.e != null) {
                        f = 10.0f;
                    } else {
                        f = 19.0f;
                    }
                    canvas.translate(M, an.M(f));
                    o.s(zu5Var, canvas, this, 0);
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
                    canvas.translate(an.M(i4 + 32), an.M(29.0f));
                    o.s(zu5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                float M2 = an.M(18.0f);
                float M3 = an.M(6.0f);
                float M4 = an.M(20.0f);
                int i5 = this.y;
                if (this.H.level == 0) {
                    i3 = an.M(6.0f);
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
                o.s(zu5Var, canvas2, this, i3);
                this.h.d(canvas2, this);
                canvas2.restore();
                i3++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(zu5Var, canvas2, this, i3);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(qo6.M0(2131754862, null));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qw.onMeasure(int, int):void");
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
