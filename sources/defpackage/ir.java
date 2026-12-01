package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class ir extends cc9 {
    public final byte c;
    public final Object d;

    public ir(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(yc2 yc2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        x77 x77Var;
        int lineTop2;
        if (yc2Var != null) {
            fd2 fd2Var = yc2Var.vb;
            z77 messageObject = yc2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    yc2Var.V2(true);
                    bq9 bq9Var = messageObject.y2;
                    ArrayList arrayList2 = bq9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) bq9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((qrb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((qrb) arrayList2.get(size)).getY() + yc2Var.u0;
                                if (z) {
                                    lineTop2 = a.getLineBottom(lineForOffset);
                                } else {
                                    lineTop2 = a.getLineTop(lineForOffset);
                                }
                                return y + lineTop2;
                            }
                        }
                    }
                } else if (messageObject.c1() == 0) {
                    if (!TextUtils.isEmpty(messageObject.z) && (x77Var = yc2Var.m3) != null) {
                        i2 = (int) yc2Var.t3;
                        charSequence = messageObject.z;
                        arrayList = x77Var.e;
                    } else {
                        yc2Var.V2(true);
                        int i3 = yc2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (yc2Var.v1) {
                            i2 = nm9.v(10.0f, yc2Var.W1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            w77 w77Var = (w77) arrayList.get(i4);
                            StaticLayout staticLayout = w77Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = w77Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (w77Var.r(arrayList, fd2Var) + w77Var.f + w77Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - w77Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + w77Var.r(arrayList, fd2Var) + i2 + w77Var.f;
                                }
                                return (int) r;
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nr) obj).f3.size();
            case 1:
                return ((ub0) obj).f3.size() + 1;
            case 2:
                return ((x81) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                b87 b87Var = ((v87) obj).r;
                if (b87Var == null) {
                    return 0;
                }
                return b87Var.f.size();
            default:
                return ((q88) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((ub0) obj).f3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((tb0) arrayList.get(i)).a;
            case 2:
                x81 x81Var = (x81) obj;
                return ((x81Var.J - (i / 12)) * 100) + (x81Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((ub0) this.d).f3.size()) {
                    return 0;
                }
                return 1;
            case 5:
                return 0;
            default:
                return super.d(i);
        }
    }

    @Override
    public final void t(defpackage.zc9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                ?? linearLayout = new LinearLayout(context);
                Paint paint = new Paint(1);
                linearLayout.a = paint;
                Paint paint2 = new Paint(1);
                linearLayout.b = paint2;
                linearLayout.setOrientation(1);
                linearLayout.setWillNotDraw(false);
                lr lrVar = new lr(context);
                linearLayout.c = lrVar;
                lrVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                linearLayout.addView(lrVar, vxe.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(etb.w0(null, etb.G6, false));
                linearLayout.addView(textView, vxe.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, gl.M(0.5f)));
                paint2.setColor(-1);
                return new zc9(linearLayout);
            case 1:
                ub0 ub0Var = (ub0) obj;
                return new zc9(new vb0(ub0Var.k3, ub0Var.getContext()));
            case 2:
                return new zc9(new u81((x81) obj, viewGroup.getContext()));
            case 3:
                return new zc9(((c72) obj).M);
            case 4:
                return new zc9(new sb((byte) 7, ((x82) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                v87 v87Var = (v87) obj;
                b97 b97Var = v87Var.d0;
                t87 t87Var = new t87(this, context2, b97Var.x, v87Var.K, b97Var.G);
                t87Var.setClipChildren(false);
                t87Var.setClipToPadding(false);
                t87Var.setDelegate(new u87(this));
                return new zc9(t87Var);
            default:
                t96 t96Var = new t96(viewGroup.getContext(), null);
                t96Var.setGravity(17);
                t96Var.setTypeface(gl.o());
                t96Var.setTextSize(1, 14.0f);
                t96Var.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
                t96Var.setEllipsize(TextUtils.TruncateAt.END);
                t96Var.setSingleLine();
                t96Var.setMaxLines(1);
                t96Var.setLayoutParams(new lc9(-2, gl.M(28.0f)));
                g4f.b(t96Var, 0.075f, 1.4f);
                return new zc9(t96Var);
        }
    }

    @Override
    public final void y(zc9 zc9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                v87 v87Var = (v87) this.d;
                p87 p87Var = v87Var.e;
                b97 b97Var = v87Var.d0;
                if (v87Var.r != null && (i = v87Var.a) != 1) {
                    View view = zc9Var.a;
                    if (view instanceof yc2) {
                        yc2 yc2Var = (yc2) view;
                        if (i == 0) {
                            u77 c = v87Var.c(yc2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            yc2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            yc2Var.o3(true, z2, false);
                            d87 d87Var = b97Var.d;
                            if (!d87Var.i && d87Var.d != null && v87Var.d(yc2Var)) {
                                z77 messageObject = yc2Var.getMessageObject();
                                d87 d87Var2 = b97Var.d;
                                dv1 dv1Var = d87Var2.d;
                                if (dv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = d87Var2.e) < 0 || d87Var2.f <= i2)) {
                                    String str = dv1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = fq9.f(messageObject, str, dv1Var.o);
                                    }
                                    d87 d87Var3 = b97Var.d;
                                    if (f != null) {
                                        d87Var3.e = f[0];
                                        d87Var3.f = f[1];
                                    } else {
                                        d87Var3.e = 0;
                                        d87Var3.f = Math.min(fg7.s1(b97Var.x).l4.W1.f(), dv1.d(messageObject));
                                    }
                                }
                            }
                            d87 d87Var4 = b97Var.d;
                            if (!d87Var4.i && d87Var4.d != null && d87Var4.e >= 0 && v87Var.d(yc2Var) && !p87Var.w()) {
                                d87 d87Var5 = b97Var.d;
                                p87Var.Z(yc2Var, d87Var5.e, d87Var5.f);
                                if (v87Var.c0) {
                                    v87Var.M = D(yc2Var, b97Var.d.e, false);
                                    v87Var.N = D(yc2Var, b97Var.d.f, true);
                                    v87Var.O = true;
                                    v87Var.c0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        yc2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(zc9 zc9Var, int i) {
    }

    private final void F(zc9 zc9Var, int i) {
    }
}
