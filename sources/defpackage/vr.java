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
public final class vr extends sc9 {
    public final byte c;
    public final Object d;

    public vr(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(ld2 ld2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        r87 r87Var;
        int lineTop2;
        if (ld2Var != null) {
            sd2 sd2Var = ld2Var.yb;
            t87 messageObject = ld2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    ld2Var.V2(true);
                    rq9 rq9Var = messageObject.y2;
                    ArrayList arrayList2 = rq9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) rq9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((jsb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((jsb) arrayList2.get(size)).getY() + ld2Var.u0;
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
                    if (!TextUtils.isEmpty(messageObject.z) && (r87Var = ld2Var.p3) != null) {
                        i2 = (int) ld2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = r87Var.f;
                    } else {
                        ld2Var.V2(true);
                        int i3 = ld2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (ld2Var.v1) {
                            i2 = dn9.w(10.0f, ld2Var.W1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            q87 q87Var = (q87) arrayList.get(i4);
                            StaticLayout staticLayout = q87Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = q87Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (q87Var.r(arrayList, sd2Var) + q87Var.f + q87Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - q87Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + q87Var.r(arrayList, sd2Var) + i2 + q87Var.f;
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
                return ((as) obj).f3.size();
            case 1:
                return ((hc0) obj).f3.size() + 1;
            case 2:
                return ((j91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                v87 v87Var = ((p97) obj).r;
                if (v87Var == null) {
                    return 0;
                }
                return v87Var.f.size();
            default:
                return ((g98) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((hc0) obj).f3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((gc0) arrayList.get(i)).a;
            case 2:
                j91 j91Var = (j91) obj;
                return ((j91Var.J - (i / 12)) * 100) + (j91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((hc0) this.d).f3.size()) {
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
    public final void t(defpackage.pd9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vr.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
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
                yr yrVar = new yr(context);
                linearLayout.c = yrVar;
                yrVar.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
                linearLayout.addView(yrVar, tye.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(xtb.w0(null, xtb.G6, false));
                linearLayout.addView(textView, tye.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, ol.M(0.5f)));
                paint2.setColor(-1);
                return new pd9(linearLayout);
            case 1:
                hc0 hc0Var = (hc0) obj;
                return new pd9(new ic0(hc0Var.k3, hc0Var.getContext()));
            case 2:
                return new pd9(new g91((j91) obj, viewGroup.getContext()));
            case 3:
                return new pd9(((p72) obj).M);
            case 4:
                return new pd9(new tb((byte) 7, ((k92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                p97 p97Var = (p97) obj;
                v97 v97Var = p97Var.d0;
                n97 n97Var = new n97(this, context2, v97Var.x, p97Var.K, v97Var.G);
                n97Var.setClipChildren(false);
                n97Var.setClipToPadding(false);
                n97Var.setDelegate(new o97(this));
                return new pd9(n97Var);
            default:
                na6 na6Var = new na6(viewGroup.getContext(), null);
                na6Var.setGravity(17);
                na6Var.setTypeface(ol.o());
                na6Var.setTextSize(1, 14.0f);
                na6Var.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
                na6Var.setEllipsize(TextUtils.TruncateAt.END);
                na6Var.setSingleLine();
                na6Var.setMaxLines(1);
                na6Var.setLayoutParams(new bd9(-2, ol.M(28.0f)));
                e5f.b(na6Var, 0.075f, 1.4f);
                return new pd9(na6Var);
        }
    }

    @Override
    public final void y(pd9 pd9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                p97 p97Var = (p97) this.d;
                j97 j97Var = p97Var.e;
                v97 v97Var = p97Var.d0;
                if (p97Var.r != null && (i = p97Var.a) != 1) {
                    View view = pd9Var.a;
                    if (view instanceof ld2) {
                        ld2 ld2Var = (ld2) view;
                        if (i == 0) {
                            o87 c = p97Var.c(ld2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ld2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            ld2Var.o3(true, z2, false);
                            x87 x87Var = v97Var.d;
                            if (!x87Var.i && x87Var.d != null && p97Var.d(ld2Var)) {
                                t87 messageObject = ld2Var.getMessageObject();
                                x87 x87Var2 = v97Var.d;
                                qv1 qv1Var = x87Var2.d;
                                if (qv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = x87Var2.e) < 0 || x87Var2.f <= i2)) {
                                    String str = qv1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = vq9.f(messageObject, str, qv1Var.o);
                                    }
                                    x87 x87Var3 = v97Var.d;
                                    if (f != null) {
                                        x87Var3.e = f[0];
                                        x87Var3.f = f[1];
                                    } else {
                                        x87Var3.e = 0;
                                        x87Var3.f = Math.min(zg7.s1(v97Var.x).l4.W1.f(), qv1.d(messageObject));
                                    }
                                }
                            }
                            x87 x87Var4 = v97Var.d;
                            if (!x87Var4.i && x87Var4.d != null && x87Var4.e >= 0 && p97Var.d(ld2Var) && !j97Var.w()) {
                                x87 x87Var5 = v97Var.d;
                                j97Var.Z(ld2Var, x87Var5.e, x87Var5.f);
                                if (p97Var.c0) {
                                    p97Var.M = D(ld2Var, v97Var.d.e, false);
                                    p97Var.N = D(ld2Var, v97Var.d.f, true);
                                    p97Var.O = true;
                                    p97Var.c0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        ld2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(pd9 pd9Var, int i) {
    }

    private final void F(pd9 pd9Var, int i) {
    }
}
