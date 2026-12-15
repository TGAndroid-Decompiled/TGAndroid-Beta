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
public final class js extends lg9 {
    public final byte c;
    public final Object d;

    public js(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(yd2 yd2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        bb7 bb7Var;
        int lineTop2;
        if (yd2Var != null) {
            fe2 fe2Var = yd2Var.Ab;
            db7 messageObject = yd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    yd2Var.W2(true);
                    gu9 gu9Var = messageObject.y2;
                    ArrayList arrayList2 = gu9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) gu9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((twb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((twb) arrayList2.get(size)).getY() + yd2Var.u0;
                                if (z) {
                                    lineTop2 = a.getLineBottom(lineForOffset);
                                } else {
                                    lineTop2 = a.getLineTop(lineForOffset);
                                }
                                return y + lineTop2;
                            }
                        }
                    }
                } else if (messageObject.d1() == 0) {
                    if (!TextUtils.isEmpty(messageObject.z) && (bb7Var = yd2Var.p3) != null) {
                        i2 = (int) yd2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = bb7Var.f;
                    } else {
                        yd2Var.W2(true);
                        int i3 = yd2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (yd2Var.v1) {
                            i2 = ss9.v(10.0f, yd2Var.W1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ab7 ab7Var = (ab7) arrayList.get(i4);
                            StaticLayout staticLayout = ab7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = ab7Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (ab7Var.r(arrayList, fe2Var) + ab7Var.f + ab7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - ab7Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + ab7Var.r(arrayList, fe2Var) + i2 + ab7Var.f;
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
                return ((os) obj).g3.size();
            case 1:
                return ((tc0) obj).g3.size() + 1;
            case 2:
                return ((y91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                fb7 fb7Var = ((zb7) obj).r;
                if (fb7Var == null) {
                    return 0;
                }
                return fb7Var.f.size();
            default:
                return ((zc8) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((tc0) obj).g3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((sc0) arrayList.get(i)).a;
            case 2:
                y91 y91Var = (y91) obj;
                return ((y91Var.J - (i / 12)) * 100) + (y91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((tc0) this.d).g3.size()) {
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
    public final void t(defpackage.hh9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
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
                ms msVar = new ms(context);
                linearLayout.c = msVar;
                msVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                linearLayout.addView(msVar, l3f.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(gyb.v0(null, gyb.A6, false));
                linearLayout.addView(textView, l3f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, bm.M(0.5f)));
                paint2.setColor(-1);
                return new hh9(linearLayout);
            case 1:
                tc0 tc0Var = (tc0) obj;
                return new hh9(new uc0(tc0Var.l3, tc0Var.getContext()));
            case 2:
                return new hh9(new v91((y91) obj, viewGroup.getContext()));
            case 3:
                return new hh9(((v72) obj).M);
            case 4:
                return new hh9(new wb((byte) 7, ((r92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                zb7 zb7Var = (zb7) obj;
                fc7 fc7Var = zb7Var.d0;
                xb7 xb7Var = new xb7(this, context2, fc7Var.x, zb7Var.K, fc7Var.G);
                xb7Var.setClipChildren(false);
                xb7Var.setClipToPadding(false);
                xb7Var.setDelegate(new yb7(this));
                return new hh9(xb7Var);
            default:
                id6 id6Var = new id6(viewGroup.getContext(), null);
                id6Var.setGravity(17);
                id6Var.setTypeface(bm.o());
                id6Var.setTextSize(1, 14.0f);
                id6Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                id6Var.setEllipsize(TextUtils.TruncateAt.END);
                id6Var.setSingleLine();
                id6Var.setMaxLines(1);
                id6Var.setLayoutParams(new tg9(-2, bm.M(28.0f)));
                v9f.b(id6Var, 0.075f, 1.4f);
                return new hh9(id6Var);
        }
    }

    @Override
    public final void y(hh9 hh9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                zb7 zb7Var = (zb7) this.d;
                tb7 tb7Var = zb7Var.e;
                fc7 fc7Var = zb7Var.d0;
                if (zb7Var.r != null && (i = zb7Var.a) != 1) {
                    View view = hh9Var.a;
                    if (view instanceof yd2) {
                        yd2 yd2Var = (yd2) view;
                        if (i == 0) {
                            ya7 c = zb7Var.c(yd2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            yd2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            yd2Var.q3(true, z2, false);
                            hb7 hb7Var = fc7Var.d;
                            if (!hb7Var.i && hb7Var.d != null && zb7Var.d(yd2Var)) {
                                db7 messageObject = yd2Var.getMessageObject();
                                hb7 hb7Var2 = fc7Var.d;
                                vv1 vv1Var = hb7Var2.d;
                                if (vv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = hb7Var2.e) < 0 || hb7Var2.f <= i2)) {
                                    String str = vv1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = ku9.f(messageObject, str, vv1Var.o);
                                    }
                                    hb7 hb7Var3 = fc7Var.d;
                                    if (f != null) {
                                        hb7Var3.e = f[0];
                                        hb7Var3.f = f[1];
                                    } else {
                                        hb7Var3.e = 0;
                                        hb7Var3.f = Math.min(oj7.s1(fc7Var.x).n4.W1.f(), vv1.d(messageObject));
                                    }
                                }
                            }
                            hb7 hb7Var4 = fc7Var.d;
                            if (!hb7Var4.i && hb7Var4.d != null && hb7Var4.e >= 0 && zb7Var.d(yd2Var) && !tb7Var.w()) {
                                hb7 hb7Var5 = fc7Var.d;
                                tb7Var.Z(yd2Var, hb7Var5.e, hb7Var5.f);
                                if (zb7Var.c0) {
                                    zb7Var.M = D(yd2Var, fc7Var.d.e, false);
                                    zb7Var.N = D(yd2Var, fc7Var.d.f, true);
                                    zb7Var.O = true;
                                    zb7Var.c0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        yd2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(hh9 hh9Var, int i) {
    }

    private final void F(hh9 hh9Var, int i) {
    }
}
