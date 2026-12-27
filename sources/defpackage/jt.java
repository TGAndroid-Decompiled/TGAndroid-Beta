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
public final class jt extends to9 {
    public final byte c;
    public final Object d;

    public jt(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(wf2 wf2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        th7 th7Var;
        int lineTop2;
        if (wf2Var != null) {
            dg2 dg2Var = wf2Var.Hb;
            vh7 messageObject = wf2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    wf2Var.h3(true);
                    m2a m2aVar = messageObject.z2;
                    ArrayList arrayList2 = m2aVar.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) m2aVar.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((aqd) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((aqd) arrayList2.get(size)).getY() + wf2Var.x0;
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
                    if (!TextUtils.isEmpty(messageObject.z) && (th7Var = wf2Var.s3) != null) {
                        i2 = (int) wf2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = th7Var.f;
                    } else {
                        wf2Var.h3(true);
                        int i3 = wf2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        if (wf2Var.y1) {
                            i2 = de9.v(10.0f, wf2Var.Z1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            sh7 sh7Var = (sh7) arrayList.get(i4);
                            StaticLayout staticLayout = sh7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = sh7Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (sh7Var.r(arrayList, dg2Var) + sh7Var.f + sh7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - sh7Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + sh7Var.r(arrayList, dg2Var) + i2 + sh7Var.f;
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
                return ((ot) obj).i3.size();
            case 1:
                return ((ce0) obj).i3.size() + 1;
            case 2:
                return ((ib1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                xh7 xh7Var = ((ri7) obj).r;
                if (xh7Var == null) {
                    return 0;
                }
                return xh7Var.f.size();
            default:
                return ((xk8) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((ce0) obj).i3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((be0) arrayList.get(i)).a;
            case 2:
                ib1 ib1Var = (ib1) obj;
                return ((ib1Var.M - (i / 12)) * 100) + (ib1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((ce0) this.d).i3.size()) {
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
    public final void t(defpackage.pp9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jt.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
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
                mt mtVar = new mt(context);
                linearLayout.c = mtVar;
                mtVar.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                linearLayout.addView(mtVar, tzg.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(ord.v0(null, ord.A6, false));
                linearLayout.addView(textView, tzg.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, an.M(0.5f)));
                paint2.setColor(-1);
                return new pp9(linearLayout);
            case 1:
                ce0 ce0Var = (ce0) obj;
                return new pp9(new de0(ce0Var.n3, ce0Var.getContext()));
            case 2:
                return new pp9(new fb1((ib1) obj, viewGroup.getContext()));
            case 3:
                return new pp9(((o92) obj).P);
            case 4:
                return new pp9(new wb((byte) 7, ((jb2) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                ri7 ri7Var = (ri7) obj;
                xi7 xi7Var = ri7Var.g0;
                pi7 pi7Var = new pi7(this, context2, xi7Var.x, ri7Var.N, xi7Var.J);
                pi7Var.setClipChildren(false);
                pi7Var.setClipToPadding(false);
                pi7Var.setDelegate(new qi7(this));
                return new pp9(pi7Var);
            default:
                pj6 pj6Var = new pj6(viewGroup.getContext(), null);
                pj6Var.setGravity(17);
                pj6Var.setTypeface(an.o());
                pj6Var.setTextSize(1, 14.0f);
                pj6Var.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
                pj6Var.setEllipsize(TextUtils.TruncateAt.END);
                pj6Var.setSingleLine();
                pj6Var.setMaxLines(1);
                pj6Var.setLayoutParams(new bp9(-2, an.M(28.0f)));
                m6h.b(pj6Var, 0.075f, 1.4f);
                return new pp9(pj6Var);
        }
    }

    @Override
    public final void y(pp9 pp9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                ri7 ri7Var = (ri7) this.d;
                li7 li7Var = ri7Var.e;
                xi7 xi7Var = ri7Var.g0;
                if (ri7Var.r != null && (i = ri7Var.a) != 1) {
                    View view = pp9Var.a;
                    if (view instanceof wf2) {
                        wf2 wf2Var = (wf2) view;
                        if (i == 0) {
                            qh7 c = ri7Var.c(wf2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            wf2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            wf2Var.B3(true, z2, false);
                            zh7 zh7Var = xi7Var.d;
                            if (!zh7Var.i && zh7Var.d != null && ri7Var.d(wf2Var)) {
                                vh7 messageObject = wf2Var.getMessageObject();
                                zh7 zh7Var2 = xi7Var.d;
                                gx1 gx1Var = zh7Var2.d;
                                if (gx1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = zh7Var2.e) < 0 || zh7Var2.f <= i2)) {
                                    String str = gx1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = q2a.f(messageObject, str, gx1Var.o);
                                    }
                                    zh7 zh7Var3 = xi7Var.d;
                                    if (f != null) {
                                        zh7Var3.e = f[0];
                                        zh7Var3.f = f[1];
                                    } else {
                                        zh7Var3.e = 0;
                                        zh7Var3.f = Math.min(kq7.w1(xi7Var.x).r4.e2.f(), gx1.d(messageObject));
                                    }
                                }
                            }
                            zh7 zh7Var4 = xi7Var.d;
                            if (!zh7Var4.i && zh7Var4.d != null && zh7Var4.e >= 0 && ri7Var.d(wf2Var) && !li7Var.w()) {
                                zh7 zh7Var5 = xi7Var.d;
                                li7Var.Z(wf2Var, zh7Var5.e, zh7Var5.f);
                                if (ri7Var.f0) {
                                    ri7Var.P = D(wf2Var, xi7Var.d.e, false);
                                    ri7Var.Q = D(wf2Var, xi7Var.d.f, true);
                                    ri7Var.R = true;
                                    ri7Var.f0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        wf2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(pp9 pp9Var, int i) {
    }

    private final void F(pp9 pp9Var, int i) {
    }
}
