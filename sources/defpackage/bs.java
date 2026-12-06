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
public final class bs extends ie9 {
    public final byte c;
    public final Object d;

    public bs(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(qd2 qd2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        i97 i97Var;
        int lineTop2;
        if (qd2Var != null) {
            xd2 xd2Var = qd2Var.xb;
            k97 messageObject = qd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    qd2Var.T2(true);
                    gs9 gs9Var = messageObject.y2;
                    ArrayList arrayList2 = gs9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) gs9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((dub) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((dub) arrayList2.get(size)).getY() + qd2Var.t0;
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
                    if (!TextUtils.isEmpty(messageObject.z) && (i97Var = qd2Var.o3) != null) {
                        i2 = (int) qd2Var.v3;
                        charSequence = messageObject.z;
                        arrayList = i97Var.f;
                    } else {
                        qd2Var.T2(true);
                        int i3 = qd2Var.t0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (qd2Var.u1) {
                            i2 = to9.w(10.0f, qd2Var.V1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            h97 h97Var = (h97) arrayList.get(i4);
                            StaticLayout staticLayout = h97Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = h97Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (h97Var.r(arrayList, xd2Var) + h97Var.f + h97Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - h97Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + h97Var.r(arrayList, xd2Var) + i2 + h97Var.f;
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
                return ((gs) obj).g3.size();
            case 1:
                return ((nc0) obj).g3.size() + 1;
            case 2:
                return ((p91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                m97 m97Var = ((ga7) obj).r;
                if (m97Var == null) {
                    return 0;
                }
                return m97Var.f.size();
            default:
                return ((va8) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((nc0) obj).g3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((mc0) arrayList.get(i)).a;
            case 2:
                p91 p91Var = (p91) obj;
                return ((p91Var.J - (i / 12)) * 100) + (p91Var.K - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((nc0) this.d).g3.size()) {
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
    public final void t(defpackage.ef9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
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
                es esVar = new es(context);
                linearLayout.c = esVar;
                esVar.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
                linearLayout.addView(esVar, n0f.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(svb.x0(null, svb.G6, false));
                linearLayout.addView(textView, n0f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, ul.M(0.5f)));
                paint2.setColor(-1);
                return new ef9(linearLayout);
            case 1:
                nc0 nc0Var = (nc0) obj;
                return new ef9(new oc0(nc0Var.l3, nc0Var.getContext()));
            case 2:
                return new ef9(new m91((p91) obj, viewGroup.getContext()));
            case 3:
                return new ef9(((u72) obj).M);
            case 4:
                return new ef9(new vb((byte) 7, ((p92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                ga7 ga7Var = (ga7) obj;
                ma7 ma7Var = ga7Var.d0;
                ea7 ea7Var = new ea7(this, context2, ma7Var.x, ga7Var.K, ma7Var.G);
                ea7Var.setClipChildren(false);
                ea7Var.setClipToPadding(false);
                ea7Var.setDelegate(new fa7(this));
                return new ef9(ea7Var);
            default:
                db6 db6Var = new db6(viewGroup.getContext(), null);
                db6Var.setGravity(17);
                db6Var.setTypeface(ul.o());
                db6Var.setTextSize(1, 14.0f);
                db6Var.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
                db6Var.setEllipsize(TextUtils.TruncateAt.END);
                db6Var.setSingleLine();
                db6Var.setMaxLines(1);
                db6Var.setLayoutParams(new qe9(-2, ul.M(28.0f)));
                b7f.b(db6Var, 0.075f, 1.4f);
                return new ef9(db6Var);
        }
    }

    @Override
    public final void y(ef9 ef9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                ga7 ga7Var = (ga7) this.d;
                aa7 aa7Var = ga7Var.e;
                ma7 ma7Var = ga7Var.d0;
                if (ga7Var.r != null && (i = ga7Var.a) != 1) {
                    View view = ef9Var.a;
                    if (view instanceof qd2) {
                        qd2 qd2Var = (qd2) view;
                        if (i == 0) {
                            f97 c = ga7Var.c(qd2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            qd2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            qd2Var.l3(true, z2, false);
                            o97 o97Var = ma7Var.d;
                            if (!o97Var.i && o97Var.d != null && ga7Var.d(qd2Var)) {
                                k97 messageObject = qd2Var.getMessageObject();
                                o97 o97Var2 = ma7Var.d;
                                vv1 vv1Var = o97Var2.d;
                                if (vv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = o97Var2.e) < 0 || o97Var2.f <= i2)) {
                                    String str = vv1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = ks9.f(messageObject, str, vv1Var.o);
                                    }
                                    o97 o97Var3 = ma7Var.d;
                                    if (f != null) {
                                        o97Var3.e = f[0];
                                        o97Var3.f = f[1];
                                    } else {
                                        o97Var3.e = 0;
                                        o97Var3.f = Math.min(qh7.s1(ma7Var.x).n4.Y1.f(), vv1.d(messageObject));
                                    }
                                }
                            }
                            o97 o97Var4 = ma7Var.d;
                            if (!o97Var4.i && o97Var4.d != null && o97Var4.e >= 0 && ga7Var.d(qd2Var) && !aa7Var.w()) {
                                o97 o97Var5 = ma7Var.d;
                                aa7Var.Z(qd2Var, o97Var5.e, o97Var5.f);
                                if (ga7Var.c0) {
                                    ga7Var.M = D(qd2Var, ma7Var.d.e, false);
                                    ga7Var.N = D(qd2Var, ma7Var.d.f, true);
                                    ga7Var.O = true;
                                    ga7Var.c0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        qd2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(ef9 ef9Var, int i) {
    }

    private final void F(ef9 ef9Var, int i) {
    }
}
