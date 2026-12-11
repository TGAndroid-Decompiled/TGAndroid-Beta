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
public final class pv extends View implements kub {
    public TL_iv.pageBlockEmbedPost E;
    public final jo5 a;
    public final zx b;
    public final ImageReceiver c;
    public final zc0 d;
    public xw e;
    public xw f;
    public xw h;
    public xw n;
    public boolean r;
    public int s;
    public int w;
    public int x;
    public int y;

    public pv(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.a = jo5Var;
        this.b = zxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        imageReceiver.q0(am.M(20.0f));
        imageReceiver.i0(am.M(32.0f), am.M(8.0f), am.M(40.0f), am.M(40.0f));
        this.d = new zc0((ewb) null);
    }

    @Override
    public final void j(ArrayList arrayList) {
        xw xwVar = this.f;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
        xw xwVar2 = this.e;
        if (xwVar2 != null) {
            arrayList.add(xwVar2);
        }
        xw xwVar3 = this.h;
        if (xwVar3 != null) {
            arrayList.add(xwVar3);
        }
        xw xwVar4 = this.n;
        if (xwVar4 != null) {
            arrayList.add(xwVar4);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.f;
        if (xwVar != null) {
            xwVar.k(this);
        }
        xw xwVar2 = this.e;
        if (xwVar2 != null) {
            xwVar2.k(this);
        }
        xw xwVar3 = this.h;
        if (xwVar3 != null) {
            xwVar3.k(this);
        }
        xw xwVar4 = this.n;
        if (xwVar4 != null) {
            xwVar4.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.f;
        if (xwVar != null) {
            xwVar.h(this);
        }
        xw xwVar2 = this.e;
        if (xwVar2 != null) {
            xwVar2.h(this);
        }
        xw xwVar3 = this.h;
        if (xwVar3 != null) {
            xwVar3.h(this);
        }
        xw xwVar4 = this.n;
        if (xwVar4 != null) {
            xwVar4.h(this);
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
            boolean z = pageblockembedpost instanceof qx;
            jo5 jo5Var = this.a;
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
                    float M = am.M(i2 + 32);
                    if (this.e != null) {
                        f = 10.0f;
                    } else {
                        f = 19.0f;
                    }
                    canvas.translate(M, am.M(f));
                    o.s(jo5Var, canvas, this, 0);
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
                    canvas.translate(am.M(i4 + 32), am.M(29.0f));
                    o.s(jo5Var, canvas, this, i);
                    this.e.d(canvas, this);
                    canvas.restore();
                    i++;
                }
                float M2 = am.M(18.0f);
                float M3 = am.M(6.0f);
                float M4 = am.M(20.0f);
                int i5 = this.y;
                if (this.E.level == 0) {
                    i3 = am.M(6.0f);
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
                o.s(jo5Var, canvas2, this, i3);
                this.h.d(canvas2, this);
                canvas2.restore();
                i3++;
            }
            if (this.n != null) {
                canvas2.save();
                canvas2.translate(this.s, this.w + this.x);
                o.s(jo5Var, canvas2, this, i3);
                this.n.d(canvas2, this);
                canvas2.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(jh6.M0(2131754862, null));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv.onMeasure(int, int):void");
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
