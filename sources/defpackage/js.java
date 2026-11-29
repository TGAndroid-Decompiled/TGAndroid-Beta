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
public final class js extends aa9 {
    public final byte c;
    public final Object d;

    public js(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(bd2 bd2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float p;
        q67 q67Var;
        int lineTop2;
        if (bd2Var != null) {
            id2 id2Var = bd2Var.vb;
            s67 messageObject = bd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    bd2Var.V2(true);
                    zn9 zn9Var = messageObject.y2;
                    ArrayList arrayList2 = zn9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) zn9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((mpb) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((mpb) arrayList2.get(size)).getY() + bd2Var.u0;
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
                    if (!TextUtils.isEmpty(messageObject.z) && (q67Var = bd2Var.m3) != null) {
                        i2 = (int) bd2Var.t3;
                        charSequence = messageObject.z;
                        arrayList = q67Var.e;
                    } else {
                        bd2Var.V2(true);
                        int i3 = bd2Var.u0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (bd2Var.v1) {
                            i2 = mk9.w(10.0f, bd2Var.W1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            p67 p67Var = (p67) arrayList.get(i4);
                            StaticLayout staticLayout = p67Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = p67Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    p = i2 + ((int) (p67Var.p(arrayList, id2Var) + p67Var.f + p67Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - p67Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    p = lineTop + p67Var.p(arrayList, id2Var) + i2 + p67Var.f;
                                }
                                return (int) p;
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
                return ((kc0) obj).f3.size() + 1;
            case 2:
                return ((m91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                u67 u67Var = ((n77) obj).r;
                if (u67Var == null) {
                    return 0;
                }
                return u67Var.f.size();
            default:
                return ((o68) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((kc0) obj).f3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((jc0) arrayList.get(i)).a;
            case 2:
                m91 m91Var = (m91) obj;
                return ((m91Var.J - (i / 12)) * 100) + (m91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((kc0) this.d).f3.size()) {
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
    public final void t(defpackage.xa9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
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
                msVar.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
                linearLayout.addView(msVar, dve.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(brb.w0(null, brb.G6, false));
                linearLayout.addView(textView, dve.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, hm.L(0.5f)));
                paint2.setColor(-1);
                return new xa9(linearLayout);
            case 1:
                kc0 kc0Var = (kc0) obj;
                return new xa9(new lc0(kc0Var.k3, kc0Var.getContext()));
            case 2:
                return new xa9(new j91((m91) obj, viewGroup.getContext()));
            case 3:
                return new xa9(((f72) obj).w);
            case 4:
                return new xa9(new tb((byte) 7, ((z82) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                n77 n77Var = (n77) obj;
                t77 t77Var = n77Var.d0;
                l77 l77Var = new l77(this, context2, t77Var.x, n77Var.K, t77Var.G);
                l77Var.setClipChildren(false);
                l77Var.setClipToPadding(false);
                l77Var.setDelegate(new m77(this));
                return new xa9(l77Var);
            default:
                n86 n86Var = new n86(viewGroup.getContext(), null);
                n86Var.setGravity(17);
                n86Var.setTypeface(hm.o());
                n86Var.setTextSize(1, 14.0f);
                n86Var.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
                n86Var.setEllipsize(TextUtils.TruncateAt.END);
                n86Var.setSingleLine();
                n86Var.setMaxLines(1);
                n86Var.setLayoutParams(new ja9(-2, hm.L(28.0f)));
                s1f.b(n86Var, 0.075f, 1.4f);
                return new xa9(n86Var);
        }
    }

    @Override
    public final void y(xa9 xa9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                n77 n77Var = (n77) this.d;
                h77 h77Var = n77Var.e;
                t77 t77Var = n77Var.d0;
                if (n77Var.r != null && (i = n77Var.a) != 1) {
                    View view = xa9Var.a;
                    if (view instanceof bd2) {
                        bd2 bd2Var = (bd2) view;
                        if (i == 0) {
                            n67 c = n77Var.c(bd2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            bd2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            bd2Var.o3(true, z2, false);
                            w67 w67Var = t77Var.d;
                            if (!w67Var.i && w67Var.d != null && n77Var.d(bd2Var)) {
                                s67 messageObject = bd2Var.getMessageObject();
                                w67 w67Var2 = t77Var.d;
                                ov1 ov1Var = w67Var2.d;
                                if (ov1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = w67Var2.e) < 0 || w67Var2.f <= i2)) {
                                    String str = ov1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = do9.f(messageObject, str, ov1Var.o);
                                    }
                                    w67 w67Var3 = t77Var.d;
                                    if (f != null) {
                                        w67Var3.e = f[0];
                                        w67Var3.f = f[1];
                                    } else {
                                        w67Var3.e = 0;
                                        w67Var3.f = Math.min(ye7.t1(t77Var.x).m4.V1.f(), ov1.d(messageObject));
                                    }
                                }
                            }
                            w67 w67Var4 = t77Var.d;
                            if (!w67Var4.i && w67Var4.d != null && w67Var4.e >= 0 && n77Var.d(bd2Var) && !h77Var.w()) {
                                w67 w67Var5 = t77Var.d;
                                h77Var.Z(bd2Var, w67Var5.e, w67Var5.f);
                                if (n77Var.c0) {
                                    n77Var.M = D(bd2Var, t77Var.d.e, false);
                                    n77Var.N = D(bd2Var, t77Var.d.f, true);
                                    n77Var.O = true;
                                    n77Var.c0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        bd2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(xa9 xa9Var, int i) {
    }

    private final void F(xa9 xa9Var, int i) {
    }
}
