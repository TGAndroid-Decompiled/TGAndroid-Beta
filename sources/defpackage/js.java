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
public final class js extends gi9 {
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
        dc7 dc7Var;
        int lineTop2;
        if (yd2Var != null) {
            fe2 fe2Var = yd2Var.Ab;
            fc7 messageObject = yd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    yd2Var.f3(true);
                    aw9 aw9Var = messageObject.z2;
                    ArrayList arrayList2 = aw9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) aw9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((azb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((azb) arrayList2.get(size)).getY() + yd2Var.u0;
                                if (z) {
                                    lineTop2 = a.getLineBottom(lineForOffset);
                                } else {
                                    lineTop2 = a.getLineTop(lineForOffset);
                                }
                                return y + lineTop2;
                            }
                        }
                    }
                } else if (messageObject.g1() == 0) {
                    if (!TextUtils.isEmpty(messageObject.z) && (dc7Var = yd2Var.p3) != null) {
                        i2 = (int) yd2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = dc7Var.f;
                    } else {
                        yd2Var.f3(true);
                        int i3 = yd2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        if (yd2Var.v1) {
                            i2 = nu9.w(10.0f, yd2Var.W1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            cc7 cc7Var = (cc7) arrayList.get(i4);
                            StaticLayout staticLayout = cc7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = cc7Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (cc7Var.r(arrayList, fe2Var) + cc7Var.f + cc7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - cc7Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + cc7Var.r(arrayList, fe2Var) + i2 + cc7Var.f;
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
                return ((os) obj).f3.size();
            case 1:
                return ((tc0) obj).f3.size() + 1;
            case 2:
                return ((v91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                hc7 hc7Var = ((bd7) obj).r;
                if (hc7Var == null) {
                    return 0;
                }
                return hc7Var.f.size();
            default:
                return ((ne8) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((tc0) obj).f3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((sc0) arrayList.get(i)).a;
            case 2:
                v91 v91Var = (v91) obj;
                return ((v91Var.J - (i / 12)) * 100) + (v91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((tc0) this.d).f3.size()) {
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
    public final void t(defpackage.cj9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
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
                linearLayout.addView(msVar, n6f.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(p0c.v0(null, p0c.A6, false));
                linearLayout.addView(textView, n6f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, bm.M(0.5f)));
                paint2.setColor(-1);
                return new cj9(linearLayout);
            case 1:
                tc0 tc0Var = (tc0) obj;
                return new cj9(new uc0(tc0Var.k3, tc0Var.getContext()));
            case 2:
                return new cj9(new s91((v91) obj, viewGroup.getContext()));
            case 3:
                return new cj9(((q72) obj).M);
            case 4:
                return new cj9(new wb((byte) 7, ((m92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                bd7 bd7Var = (bd7) obj;
                hd7 hd7Var = bd7Var.d0;
                zc7 zc7Var = new zc7(this, context2, hd7Var.x, bd7Var.K, hd7Var.G);
                zc7Var.setClipChildren(false);
                zc7Var.setClipToPadding(false);
                zc7Var.setDelegate(new ad7(this));
                return new cj9(zc7Var);
            default:
                ud6 ud6Var = new ud6(viewGroup.getContext(), null);
                ud6Var.setGravity(17);
                ud6Var.setTypeface(bm.o());
                ud6Var.setTextSize(1, 14.0f);
                ud6Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                ud6Var.setEllipsize(TextUtils.TruncateAt.END);
                ud6Var.setSingleLine();
                ud6Var.setMaxLines(1);
                ud6Var.setLayoutParams(new oi9(-2, bm.M(28.0f)));
                bdf.b(ud6Var, 0.075f, 1.4f);
                return new cj9(ud6Var);
        }
    }

    @Override
    public final void y(cj9 cj9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                bd7 bd7Var = (bd7) this.d;
                vc7 vc7Var = bd7Var.e;
                hd7 hd7Var = bd7Var.d0;
                if (bd7Var.r != null && (i = bd7Var.a) != 1) {
                    View view = cj9Var.a;
                    if (view instanceof yd2) {
                        yd2 yd2Var = (yd2) view;
                        if (i == 0) {
                            ac7 c = bd7Var.c(yd2Var.getMessageObject());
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
                            yd2Var.z3(true, z2, false);
                            jc7 jc7Var = hd7Var.d;
                            if (!jc7Var.i && jc7Var.d != null && bd7Var.d(yd2Var)) {
                                fc7 messageObject = yd2Var.getMessageObject();
                                jc7 jc7Var2 = hd7Var.d;
                                ov1 ov1Var = jc7Var2.d;
                                if (ov1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = jc7Var2.e) < 0 || jc7Var2.f <= i2)) {
                                    String str = ov1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = ew9.f(messageObject, str, ov1Var.o);
                                    }
                                    jc7 jc7Var3 = hd7Var.d;
                                    if (f != null) {
                                        jc7Var3.e = f[0];
                                        jc7Var3.f = f[1];
                                    } else {
                                        jc7Var3.e = 0;
                                        jc7Var3.f = Math.min(pk7.u1(hd7Var.x).n4.c2.f(), ov1.d(messageObject));
                                    }
                                }
                            }
                            jc7 jc7Var4 = hd7Var.d;
                            if (!jc7Var4.i && jc7Var4.d != null && jc7Var4.e >= 0 && bd7Var.d(yd2Var) && !vc7Var.w()) {
                                jc7 jc7Var5 = hd7Var.d;
                                vc7Var.Z(yd2Var, jc7Var5.e, jc7Var5.f);
                                if (bd7Var.c0) {
                                    bd7Var.M = D(yd2Var, hd7Var.d.e, false);
                                    bd7Var.N = D(yd2Var, hd7Var.d.f, true);
                                    bd7Var.O = true;
                                    bd7Var.c0 = false;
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

    private final void E(cj9 cj9Var, int i) {
    }

    private final void F(cj9 cj9Var, int i) {
    }
}
