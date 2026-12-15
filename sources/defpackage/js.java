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
public final class js extends fg9 {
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
        va7 va7Var;
        int lineTop2;
        if (yd2Var != null) {
            fe2 fe2Var = yd2Var.Ab;
            xa7 messageObject = yd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    yd2Var.V2(true);
                    zt9 zt9Var = messageObject.y2;
                    ArrayList arrayList2 = zt9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) zt9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((iwb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((iwb) arrayList2.get(size)).getY() + yd2Var.u0;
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
                    if (!TextUtils.isEmpty(messageObject.z) && (va7Var = yd2Var.p3) != null) {
                        i2 = (int) yd2Var.w3;
                        charSequence = messageObject.z;
                        arrayList = va7Var.f;
                    } else {
                        yd2Var.V2(true);
                        int i3 = yd2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (yd2Var.v1) {
                            i2 = ms9.v(10.0f, yd2Var.W1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ua7 ua7Var = (ua7) arrayList.get(i4);
                            StaticLayout staticLayout = ua7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = ua7Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (ua7Var.r(arrayList, fe2Var) + ua7Var.f + ua7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - ua7Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + ua7Var.r(arrayList, fe2Var) + i2 + ua7Var.f;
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
                za7 za7Var = ((sb7) obj).r;
                if (za7Var == null) {
                    return 0;
                }
                return za7Var.f.size();
            default:
                return ((tc8) obj).f.size();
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
    public final void t(defpackage.bh9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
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
                linearLayout.addView(msVar, x2f.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(vxb.v0(null, vxb.A6, false));
                linearLayout.addView(textView, x2f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, bm.M(0.5f)));
                paint2.setColor(-1);
                return new bh9(linearLayout);
            case 1:
                tc0 tc0Var = (tc0) obj;
                return new bh9(new uc0(tc0Var.l3, tc0Var.getContext()));
            case 2:
                return new bh9(new v91((y91) obj, viewGroup.getContext()));
            case 3:
                return new bh9(((v72) obj).M);
            case 4:
                return new bh9(new wb((byte) 7, ((r92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                sb7 sb7Var = (sb7) obj;
                yb7 yb7Var = sb7Var.d0;
                qb7 qb7Var = new qb7(this, context2, yb7Var.x, sb7Var.K, yb7Var.G);
                qb7Var.setClipChildren(false);
                qb7Var.setClipToPadding(false);
                qb7Var.setDelegate(new rb7(this));
                return new bh9(qb7Var);
            default:
                dd6 dd6Var = new dd6(viewGroup.getContext(), null);
                dd6Var.setGravity(17);
                dd6Var.setTypeface(bm.o());
                dd6Var.setTextSize(1, 14.0f);
                dd6Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                dd6Var.setEllipsize(TextUtils.TruncateAt.END);
                dd6Var.setSingleLine();
                dd6Var.setMaxLines(1);
                dd6Var.setLayoutParams(new ng9(-2, bm.M(28.0f)));
                h9f.b(dd6Var, 0.075f, 1.4f);
                return new bh9(dd6Var);
        }
    }

    @Override
    public final void y(bh9 bh9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                sb7 sb7Var = (sb7) this.d;
                mb7 mb7Var = sb7Var.e;
                yb7 yb7Var = sb7Var.d0;
                if (sb7Var.r != null && (i = sb7Var.a) != 1) {
                    View view = bh9Var.a;
                    if (view instanceof yd2) {
                        yd2 yd2Var = (yd2) view;
                        if (i == 0) {
                            sa7 c = sb7Var.c(yd2Var.getMessageObject());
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
                            yd2Var.p3(true, z2, false);
                            bb7 bb7Var = yb7Var.d;
                            if (!bb7Var.i && bb7Var.d != null && sb7Var.d(yd2Var)) {
                                xa7 messageObject = yd2Var.getMessageObject();
                                bb7 bb7Var2 = yb7Var.d;
                                vv1 vv1Var = bb7Var2.d;
                                if (vv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = bb7Var2.e) < 0 || bb7Var2.f <= i2)) {
                                    String str = vv1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = du9.f(messageObject, str, vv1Var.o);
                                    }
                                    bb7 bb7Var3 = yb7Var.d;
                                    if (f != null) {
                                        bb7Var3.e = f[0];
                                        bb7Var3.f = f[1];
                                    } else {
                                        bb7Var3.e = 0;
                                        bb7Var3.f = Math.min(ij7.s1(yb7Var.x).n4.W1.f(), vv1.d(messageObject));
                                    }
                                }
                            }
                            bb7 bb7Var4 = yb7Var.d;
                            if (!bb7Var4.i && bb7Var4.d != null && bb7Var4.e >= 0 && sb7Var.d(yd2Var) && !mb7Var.w()) {
                                bb7 bb7Var5 = yb7Var.d;
                                mb7Var.Z(yd2Var, bb7Var5.e, bb7Var5.f);
                                if (sb7Var.c0) {
                                    sb7Var.M = D(yd2Var, yb7Var.d.e, false);
                                    sb7Var.N = D(yd2Var, yb7Var.d.f, true);
                                    sb7Var.O = true;
                                    sb7Var.c0 = false;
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

    private final void E(bh9 bh9Var, int i) {
    }

    private final void F(bh9 bh9Var, int i) {
    }
}
