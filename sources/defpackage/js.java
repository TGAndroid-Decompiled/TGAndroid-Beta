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
public final class js extends ig9 {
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
        ya7 ya7Var;
        int lineTop2;
        if (yd2Var != null) {
            fe2 fe2Var = yd2Var.Ab;
            ab7 messageObject = yd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    yd2Var.W2(true);
                    cu9 cu9Var = messageObject.y2;
                    ArrayList arrayList2 = cu9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) cu9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((pwb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((pwb) arrayList2.get(size)).getY() + yd2Var.u0;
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
                    if (!TextUtils.isEmpty(messageObject.z) && (ya7Var = yd2Var.p3) != null) {
                        i2 = (int) yd2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = ya7Var.f;
                    } else {
                        yd2Var.W2(true);
                        int i3 = yd2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (yd2Var.v1) {
                            i2 = ps9.v(10.0f, yd2Var.W1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            xa7 xa7Var = (xa7) arrayList.get(i4);
                            StaticLayout staticLayout = xa7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = xa7Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (xa7Var.r(arrayList, fe2Var) + xa7Var.f + xa7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - xa7Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + xa7Var.r(arrayList, fe2Var) + i2 + xa7Var.f;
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
                cb7 cb7Var = ((wb7) obj).r;
                if (cb7Var == null) {
                    return 0;
                }
                return cb7Var.f.size();
            default:
                return ((wc8) obj).f.size();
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
    public final void t(defpackage.eh9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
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
                linearLayout.addView(msVar, h3f.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(cyb.v0(null, cyb.A6, false));
                linearLayout.addView(textView, h3f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, bm.M(0.5f)));
                paint2.setColor(-1);
                return new eh9(linearLayout);
            case 1:
                tc0 tc0Var = (tc0) obj;
                return new eh9(new uc0(tc0Var.l3, tc0Var.getContext()));
            case 2:
                return new eh9(new v91((y91) obj, viewGroup.getContext()));
            case 3:
                return new eh9(((v72) obj).M);
            case 4:
                return new eh9(new wb((byte) 7, ((r92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                wb7 wb7Var = (wb7) obj;
                cc7 cc7Var = wb7Var.d0;
                ub7 ub7Var = new ub7(this, context2, cc7Var.x, wb7Var.K, cc7Var.G);
                ub7Var.setClipChildren(false);
                ub7Var.setClipToPadding(false);
                ub7Var.setDelegate(new vb7(this));
                return new eh9(ub7Var);
            default:
                fd6 fd6Var = new fd6(viewGroup.getContext(), null);
                fd6Var.setGravity(17);
                fd6Var.setTypeface(bm.o());
                fd6Var.setTextSize(1, 14.0f);
                fd6Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                fd6Var.setEllipsize(TextUtils.TruncateAt.END);
                fd6Var.setSingleLine();
                fd6Var.setMaxLines(1);
                fd6Var.setLayoutParams(new qg9(-2, bm.M(28.0f)));
                r9f.b(fd6Var, 0.075f, 1.4f);
                return new eh9(fd6Var);
        }
    }

    @Override
    public final void y(eh9 eh9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                wb7 wb7Var = (wb7) this.d;
                qb7 qb7Var = wb7Var.e;
                cc7 cc7Var = wb7Var.d0;
                if (wb7Var.r != null && (i = wb7Var.a) != 1) {
                    View view = eh9Var.a;
                    if (view instanceof yd2) {
                        yd2 yd2Var = (yd2) view;
                        if (i == 0) {
                            va7 c = wb7Var.c(yd2Var.getMessageObject());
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
                            eb7 eb7Var = cc7Var.d;
                            if (!eb7Var.i && eb7Var.d != null && wb7Var.d(yd2Var)) {
                                ab7 messageObject = yd2Var.getMessageObject();
                                eb7 eb7Var2 = cc7Var.d;
                                vv1 vv1Var = eb7Var2.d;
                                if (vv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = eb7Var2.e) < 0 || eb7Var2.f <= i2)) {
                                    String str = vv1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = gu9.f(messageObject, str, vv1Var.o);
                                    }
                                    eb7 eb7Var3 = cc7Var.d;
                                    if (f != null) {
                                        eb7Var3.e = f[0];
                                        eb7Var3.f = f[1];
                                    } else {
                                        eb7Var3.e = 0;
                                        eb7Var3.f = Math.min(lj7.s1(cc7Var.x).n4.W1.f(), vv1.d(messageObject));
                                    }
                                }
                            }
                            eb7 eb7Var4 = cc7Var.d;
                            if (!eb7Var4.i && eb7Var4.d != null && eb7Var4.e >= 0 && wb7Var.d(yd2Var) && !qb7Var.w()) {
                                eb7 eb7Var5 = cc7Var.d;
                                qb7Var.Z(yd2Var, eb7Var5.e, eb7Var5.f);
                                if (wb7Var.c0) {
                                    wb7Var.M = D(yd2Var, cc7Var.d.e, false);
                                    wb7Var.N = D(yd2Var, cc7Var.d.f, true);
                                    wb7Var.O = true;
                                    wb7Var.c0 = false;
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

    private final void E(eh9 eh9Var, int i) {
    }

    private final void F(eh9 eh9Var, int i) {
    }
}
