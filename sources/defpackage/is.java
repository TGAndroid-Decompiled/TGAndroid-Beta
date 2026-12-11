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
public final class is extends df9 {
    public final byte c;
    public final Object d;

    public is(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(td2 td2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        aa7 aa7Var;
        int lineTop2;
        if (td2Var != null) {
            ae2 ae2Var = td2Var.xb;
            ca7 messageObject = td2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    td2Var.X2(true);
                    us9 us9Var = messageObject.y2;
                    ArrayList arrayList2 = us9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) us9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((vub) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((vub) arrayList2.get(size)).getY() + td2Var.t0;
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
                    if (!TextUtils.isEmpty(messageObject.z) && (aa7Var = td2Var.o3) != null) {
                        i2 = (int) td2Var.v3;
                        charSequence = messageObject.z;
                        arrayList = aa7Var.f;
                    } else {
                        td2Var.X2(true);
                        int i3 = td2Var.t0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (td2Var.u1) {
                            i2 = gp9.w(10.0f, td2Var.V1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            z97 z97Var = (z97) arrayList.get(i4);
                            StaticLayout staticLayout = z97Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = z97Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (z97Var.r(arrayList, ae2Var) + z97Var.f + z97Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - z97Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + z97Var.r(arrayList, ae2Var) + i2 + z97Var.f;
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
                return ((ns) obj).g3.size();
            case 1:
                return ((sc0) obj).g3.size() + 1;
            case 2:
                return ((v91) obj).L;
            case 3:
            case 4:
                return 1;
            case 5:
                ea7 ea7Var = ((ya7) obj).r;
                if (ea7Var == null) {
                    return 0;
                }
                return ea7Var.f.size();
            default:
                return ((rb8) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((sc0) obj).g3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((rc0) arrayList.get(i)).a;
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
                if (i < ((sc0) this.d).g3.size()) {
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
    public final void t(defpackage.zf9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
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
                ls lsVar = new ls(context);
                linearLayout.c = lsVar;
                lsVar.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
                linearLayout.addView(lsVar, b1f.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(jwb.x0(null, jwb.G6, false));
                linearLayout.addView(textView, b1f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, am.M(0.5f)));
                paint2.setColor(-1);
                return new zf9(linearLayout);
            case 1:
                sc0 sc0Var = (sc0) obj;
                return new zf9(new tc0(sc0Var.l3, sc0Var.getContext()));
            case 2:
                return new zf9(new s91((v91) obj, viewGroup.getContext()));
            case 3:
                return new zf9(((v72) obj).M);
            case 4:
                return new zf9(new vb((byte) 7, ((r92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                ya7 ya7Var = (ya7) obj;
                eb7 eb7Var = ya7Var.d0;
                wa7 wa7Var = new wa7(this, context2, eb7Var.x, ya7Var.K, eb7Var.G);
                wa7Var.setClipChildren(false);
                wa7Var.setClipToPadding(false);
                wa7Var.setDelegate(new xa7(this));
                return new zf9(wa7Var);
            default:
                hc6 hc6Var = new hc6(viewGroup.getContext(), null);
                hc6Var.setGravity(17);
                hc6Var.setTypeface(am.o());
                hc6Var.setTextSize(1, 14.0f);
                hc6Var.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
                hc6Var.setEllipsize(TextUtils.TruncateAt.END);
                hc6Var.setSingleLine();
                hc6Var.setMaxLines(1);
                hc6Var.setLayoutParams(new lf9(-2, am.M(28.0f)));
                n7f.b(hc6Var, 0.075f, 1.4f);
                return new zf9(hc6Var);
        }
    }

    @Override
    public final void y(zf9 zf9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                ya7 ya7Var = (ya7) this.d;
                sa7 sa7Var = ya7Var.e;
                eb7 eb7Var = ya7Var.d0;
                if (ya7Var.r != null && (i = ya7Var.a) != 1) {
                    View view = zf9Var.a;
                    if (view instanceof td2) {
                        td2 td2Var = (td2) view;
                        if (i == 0) {
                            x97 c = ya7Var.c(td2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            td2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            td2Var.p3(true, z2, false);
                            ga7 ga7Var = eb7Var.d;
                            if (!ga7Var.i && ga7Var.d != null && ya7Var.d(td2Var)) {
                                ca7 messageObject = td2Var.getMessageObject();
                                ga7 ga7Var2 = eb7Var.d;
                                wv1 wv1Var = ga7Var2.d;
                                if (wv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = ga7Var2.e) < 0 || ga7Var2.f <= i2)) {
                                    String str = wv1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = ys9.f(messageObject, str, wv1Var.o);
                                    }
                                    ga7 ga7Var3 = eb7Var.d;
                                    if (f != null) {
                                        ga7Var3.e = f[0];
                                        ga7Var3.f = f[1];
                                    } else {
                                        ga7Var3.e = 0;
                                        ga7Var3.f = Math.min(li7.s1(eb7Var.x).n4.X1.f(), wv1.d(messageObject));
                                    }
                                }
                            }
                            ga7 ga7Var4 = eb7Var.d;
                            if (!ga7Var4.i && ga7Var4.d != null && ga7Var4.e >= 0 && ya7Var.d(td2Var) && !sa7Var.w()) {
                                ga7 ga7Var5 = eb7Var.d;
                                sa7Var.Z(td2Var, ga7Var5.e, ga7Var5.f);
                                if (ya7Var.c0) {
                                    ya7Var.M = D(td2Var, eb7Var.d.e, false);
                                    ya7Var.N = D(td2Var, eb7Var.d.f, true);
                                    ya7Var.O = true;
                                    ya7Var.c0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        td2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(zf9 zf9Var, int i) {
    }

    private final void F(zf9 zf9Var, int i) {
    }
}
