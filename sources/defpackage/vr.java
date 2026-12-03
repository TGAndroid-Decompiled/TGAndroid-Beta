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
public final class vr extends rc9 {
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
        q87 q87Var;
        int lineTop2;
        if (ld2Var != null) {
            sd2 sd2Var = ld2Var.yb;
            s87 messageObject = ld2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    ld2Var.V2(true);
                    qq9 qq9Var = messageObject.y2;
                    ArrayList arrayList2 = qq9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) qq9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((isb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((isb) arrayList2.get(size)).getY() + ld2Var.u0;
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
                    if (!TextUtils.isEmpty(messageObject.z) && (q87Var = ld2Var.p3) != null) {
                        i2 = (int) ld2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = q87Var.f;
                    } else {
                        ld2Var.V2(true);
                        int i3 = ld2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (ld2Var.v1) {
                            i2 = cn9.w(10.0f, ld2Var.W1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            p87 p87Var = (p87) arrayList.get(i4);
                            StaticLayout staticLayout = p87Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = p87Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (p87Var.r(arrayList, sd2Var) + p87Var.f + p87Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - p87Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + p87Var.r(arrayList, sd2Var) + i2 + p87Var.f;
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
                u87 u87Var = ((o97) obj).r;
                if (u87Var == null) {
                    return 0;
                }
                return u87Var.f.size();
            default:
                return ((f98) obj).f.size();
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
    public final void t(defpackage.od9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vr.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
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
                linearLayout.addView(yrVar, sye.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(wtb.w0(null, wtb.G6, false));
                linearLayout.addView(textView, sye.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, ol.M(0.5f)));
                paint2.setColor(-1);
                return new od9(linearLayout);
            case 1:
                hc0 hc0Var = (hc0) obj;
                return new od9(new ic0(hc0Var.k3, hc0Var.getContext()));
            case 2:
                return new od9(new g91((j91) obj, viewGroup.getContext()));
            case 3:
                return new od9(((p72) obj).M);
            case 4:
                return new od9(new tb((byte) 7, ((k92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                o97 o97Var = (o97) obj;
                u97 u97Var = o97Var.d0;
                m97 m97Var = new m97(this, context2, u97Var.x, o97Var.K, u97Var.G);
                m97Var.setClipChildren(false);
                m97Var.setClipToPadding(false);
                m97Var.setDelegate(new n97(this));
                return new od9(m97Var);
            default:
                ma6 ma6Var = new ma6(viewGroup.getContext(), null);
                ma6Var.setGravity(17);
                ma6Var.setTypeface(ol.o());
                ma6Var.setTextSize(1, 14.0f);
                ma6Var.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
                ma6Var.setEllipsize(TextUtils.TruncateAt.END);
                ma6Var.setSingleLine();
                ma6Var.setMaxLines(1);
                ma6Var.setLayoutParams(new ad9(-2, ol.M(28.0f)));
                d5f.b(ma6Var, 0.075f, 1.4f);
                return new od9(ma6Var);
        }
    }

    @Override
    public final void y(od9 od9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                o97 o97Var = (o97) this.d;
                i97 i97Var = o97Var.e;
                u97 u97Var = o97Var.d0;
                if (o97Var.r != null && (i = o97Var.a) != 1) {
                    View view = od9Var.a;
                    if (view instanceof ld2) {
                        ld2 ld2Var = (ld2) view;
                        if (i == 0) {
                            n87 c = o97Var.c(ld2Var.getMessageObject());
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
                            w87 w87Var = u97Var.d;
                            if (!w87Var.i && w87Var.d != null && o97Var.d(ld2Var)) {
                                s87 messageObject = ld2Var.getMessageObject();
                                w87 w87Var2 = u97Var.d;
                                qv1 qv1Var = w87Var2.d;
                                if (qv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = w87Var2.e) < 0 || w87Var2.f <= i2)) {
                                    String str = qv1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = uq9.f(messageObject, str, qv1Var.o);
                                    }
                                    w87 w87Var3 = u97Var.d;
                                    if (f != null) {
                                        w87Var3.e = f[0];
                                        w87Var3.f = f[1];
                                    } else {
                                        w87Var3.e = 0;
                                        w87Var3.f = Math.min(yg7.s1(u97Var.x).l4.X1.f(), qv1.d(messageObject));
                                    }
                                }
                            }
                            w87 w87Var4 = u97Var.d;
                            if (!w87Var4.i && w87Var4.d != null && w87Var4.e >= 0 && o97Var.d(ld2Var) && !i97Var.w()) {
                                w87 w87Var5 = u97Var.d;
                                i97Var.Z(ld2Var, w87Var5.e, w87Var5.f);
                                if (o97Var.c0) {
                                    o97Var.M = D(ld2Var, u97Var.d.e, false);
                                    o97Var.N = D(ld2Var, u97Var.d.f, true);
                                    o97Var.O = true;
                                    o97Var.c0 = false;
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

    private final void E(od9 od9Var, int i) {
    }

    private final void F(od9 od9Var, int i) {
    }
}
