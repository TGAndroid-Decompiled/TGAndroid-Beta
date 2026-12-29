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
public final class vs extends gh9 {
    public final byte c;
    public final Object d;

    public vs(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(pd2 pd2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float s;
        ac7 ac7Var;
        int lineTop2;
        if (pd2Var != null) {
            wd2 wd2Var = pd2Var.Vb;
            dc7 messageObject = pd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    pd2Var.j3(true);
                    xu9 xu9Var = messageObject.z2;
                    ArrayList arrayList2 = xu9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) xu9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((ike) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((ike) arrayList2.get(size)).getY() + pd2Var.x0;
                                if (z) {
                                    lineTop2 = a.getLineBottom(lineForOffset);
                                } else {
                                    lineTop2 = a.getLineTop(lineForOffset);
                                }
                                return y + lineTop2;
                            }
                        }
                    }
                } else if (messageObject.h1() == 0) {
                    if (!TextUtils.isEmpty(messageObject.z) && (ac7Var = pd2Var.s3) != null) {
                        i2 = (int) pd2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = ac7Var.f;
                    } else {
                        pd2Var.j3(true);
                        int i3 = pd2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        if (pd2Var.y1) {
                            i2 = y69.v(10.0f, pd2Var.Z1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            zb7 zb7Var = (zb7) arrayList.get(i4);
                            StaticLayout staticLayout = zb7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = zb7Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    s = i2 + ((int) (zb7Var.s(arrayList, wd2Var) + zb7Var.f + zb7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - zb7Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    s = lineTop + zb7Var.s(arrayList, wd2Var) + i2 + zb7Var.f;
                                }
                                return (int) s;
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
                return ((at) obj).i3.size();
            case 1:
                return ((md0) obj).i3.size() + 1;
            case 2:
                return ((ea1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                fc7 fc7Var = ((wc7) obj).r;
                if (fc7Var == null) {
                    return 0;
                }
                return fc7Var.f.size();
            default:
                return ((me8) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((md0) obj).i3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((ld0) arrayList.get(i)).a;
            case 2:
                ea1 ea1Var = (ea1) obj;
                return ((ea1Var.M - (i / 12)) * 100) + (ea1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((md0) this.d).i3.size()) {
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
    public final void t(defpackage.ci9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vs.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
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
                ys ysVar = new ys(context);
                linearLayout.c = ysVar;
                ysVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                linearLayout.addView(ysVar, euh.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(yle.v0(null, yle.A6, false));
                linearLayout.addView(textView, euh.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, nm.M(0.5f)));
                paint2.setColor(-1);
                return new ci9(linearLayout);
            case 1:
                md0 md0Var = (md0) obj;
                return new ci9(new nd0(md0Var.n3, md0Var.getContext()));
            case 2:
                return new ci9(new ba1((ea1) obj, viewGroup.getContext()));
            case 3:
                return new ci9(((p72) obj).P);
            case 4:
                return new ci9(new ub((byte) 7, ((j92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                wc7 wc7Var = (wc7) obj;
                cd7 cd7Var = wc7Var.g0;
                vc7 vc7Var = new vc7(this, context2, cd7Var.x, wc7Var.N, cd7Var.J);
                vc7Var.setClipChildren(false);
                vc7Var.setClipToPadding(false);
                vc7Var.setDelegate(new nk4(this));
                return new ci9(vc7Var);
            default:
                od6 od6Var = new od6(viewGroup.getContext(), null);
                od6Var.setGravity(17);
                od6Var.setTypeface(nm.o());
                od6Var.setTextSize(1, 14.0f);
                od6Var.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
                od6Var.setEllipsize(TextUtils.TruncateAt.END);
                od6Var.setSingleLine();
                od6Var.setMaxLines(1);
                od6Var.setLayoutParams(new oh9(-2, nm.M(28.0f)));
                u0i.b(od6Var, 0.075f, 1.4f);
                return new ci9(od6Var);
        }
    }

    @Override
    public final void y(ci9 ci9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                wc7 wc7Var = (wc7) this.d;
                rc7 rc7Var = wc7Var.e;
                cd7 cd7Var = wc7Var.g0;
                if (wc7Var.r != null && (i = wc7Var.a) != 1) {
                    View view = ci9Var.a;
                    if (view instanceof pd2) {
                        pd2 pd2Var = (pd2) view;
                        if (i == 0) {
                            xb7 c = wc7Var.c(pd2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            pd2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            pd2Var.D3(true, z2, false);
                            hc7 hc7Var = cd7Var.d;
                            if (!hc7Var.i && hc7Var.d != null && wc7Var.d(pd2Var)) {
                                dc7 messageObject = pd2Var.getMessageObject();
                                hc7 hc7Var2 = cd7Var.d;
                                pv1 pv1Var = hc7Var2.d;
                                if (pv1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = hc7Var2.e) < 0 || hc7Var2.f <= i2)) {
                                    String str = pv1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = cv9.f(messageObject, str, pv1Var.o);
                                    }
                                    hc7 hc7Var3 = cd7Var.d;
                                    if (f != null) {
                                        hc7Var3.e = f[0];
                                        hc7Var3.f = f[1];
                                    } else {
                                        hc7Var3.e = 0;
                                        hc7Var3.f = Math.min(mk7.w1(cd7Var.x).r4.f2.f(), pv1.d(messageObject));
                                    }
                                }
                            }
                            hc7 hc7Var4 = cd7Var.d;
                            if (!hc7Var4.i && hc7Var4.d != null && hc7Var4.e >= 0 && wc7Var.d(pd2Var) && !rc7Var.w()) {
                                hc7 hc7Var5 = cd7Var.d;
                                rc7Var.a0(pd2Var, hc7Var5.e, hc7Var5.f);
                                if (wc7Var.f0) {
                                    wc7Var.P = D(pd2Var, cd7Var.d.e, false);
                                    wc7Var.Q = D(pd2Var, cd7Var.d.f, true);
                                    wc7Var.R = true;
                                    wc7Var.f0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        pd2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(ci9 ci9Var, int i) {
    }

    private final void F(ci9 ci9Var, int i) {
    }
}
