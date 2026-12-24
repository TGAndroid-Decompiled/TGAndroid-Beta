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
public final class lt extends zo9 {
    public final byte c;
    public final Object d;

    public lt(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(eg2 eg2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        di7 di7Var;
        int lineTop2;
        if (eg2Var != null) {
            lg2 lg2Var = eg2Var.Hb;
            fi7 messageObject = eg2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    eg2Var.g3(true);
                    t2a t2aVar = messageObject.z2;
                    ArrayList arrayList2 = t2aVar.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) t2aVar.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((w6c) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((w6c) arrayList2.get(size)).getY() + eg2Var.x0;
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
                    if (!TextUtils.isEmpty(messageObject.z) && (di7Var = eg2Var.s3) != null) {
                        i2 = (int) eg2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = di7Var.f;
                    } else {
                        eg2Var.g3(true);
                        int i3 = eg2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        if (eg2Var.y1) {
                            i2 = dg9.w(10.0f, eg2Var.Z1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ci7 ci7Var = (ci7) arrayList.get(i4);
                            StaticLayout staticLayout = ci7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = ci7Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (ci7Var.r(arrayList, lg2Var) + ci7Var.f + ci7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - ci7Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + ci7Var.r(arrayList, lg2Var) + i2 + ci7Var.f;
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
                return ((qt) obj).i3.size();
            case 1:
                return ((ee0) obj).i3.size() + 1;
            case 2:
                return ((ob1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                hi7 hi7Var = ((aj7) obj).r;
                if (hi7Var == null) {
                    return 0;
                }
                return hi7Var.f.size();
            default:
                return ((cl8) obj).f.size();
        }
    }

    @Override
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList arrayList = ((ee0) obj).i3;
                if (i >= arrayList.size()) {
                    return 1L;
                }
                return ((de0) arrayList.get(i)).a;
            case 2:
                ob1 ob1Var = (ob1) obj;
                return ((ob1Var.M - (i / 12)) * 100) + (ob1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                if (i < ((ee0) this.d).i3.size()) {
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
    public final void t(defpackage.vp9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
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
                ot otVar = new ot(context);
                linearLayout.c = otVar;
                otVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                linearLayout.addView(otVar, mgf.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(l8c.v0(null, l8c.A6, false));
                linearLayout.addView(textView, mgf.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, cn.M(0.5f)));
                paint2.setColor(-1);
                return new vp9(linearLayout);
            case 1:
                ee0 ee0Var = (ee0) obj;
                return new vp9(new fe0(ee0Var.n3, ee0Var.getContext()));
            case 2:
                return new vp9(new lb1((ob1) obj, viewGroup.getContext()));
            case 3:
                return new vp9(((v92) obj).P);
            case 4:
                return new vp9(new wb((byte) 7, ((rb2) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                aj7 aj7Var = (aj7) obj;
                gj7 gj7Var = aj7Var.g0;
                yi7 yi7Var = new yi7(this, context2, gj7Var.x, aj7Var.N, gj7Var.J);
                yi7Var.setClipChildren(false);
                yi7Var.setClipToPadding(false);
                yi7Var.setDelegate(new zi7(this));
                return new vp9(yi7Var);
            default:
                vj6 vj6Var = new vj6(viewGroup.getContext(), null);
                vj6Var.setGravity(17);
                vj6Var.setTypeface(cn.o());
                vj6Var.setTextSize(1, 14.0f);
                vj6Var.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
                vj6Var.setEllipsize(TextUtils.TruncateAt.END);
                vj6Var.setSingleLine();
                vj6Var.setMaxLines(1);
                vj6Var.setLayoutParams(new hp9(-2, cn.M(28.0f)));
                anf.b(vj6Var, 0.075f, 1.4f);
                return new vp9(vj6Var);
        }
    }

    @Override
    public final void y(vp9 vp9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                aj7 aj7Var = (aj7) this.d;
                ui7 ui7Var = aj7Var.e;
                gj7 gj7Var = aj7Var.g0;
                if (aj7Var.r != null && (i = aj7Var.a) != 1) {
                    View view = vp9Var.a;
                    if (view instanceof eg2) {
                        eg2 eg2Var = (eg2) view;
                        if (i == 0) {
                            ai7 c = aj7Var.c(eg2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            eg2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            eg2Var.A3(true, z2, false);
                            ji7 ji7Var = gj7Var.d;
                            if (!ji7Var.i && ji7Var.d != null && aj7Var.d(eg2Var)) {
                                fi7 messageObject = eg2Var.getMessageObject();
                                ji7 ji7Var2 = gj7Var.d;
                                nx1 nx1Var = ji7Var2.d;
                                if (nx1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = ji7Var2.e) < 0 || ji7Var2.f <= i2)) {
                                    String str = nx1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = x2a.f(messageObject, str, nx1Var.o);
                                    }
                                    ji7 ji7Var3 = gj7Var.d;
                                    if (f != null) {
                                        ji7Var3.e = f[0];
                                        ji7Var3.f = f[1];
                                    } else {
                                        ji7Var3.e = 0;
                                        ji7Var3.f = Math.min(pq7.v1(gj7Var.x).r4.c2.f(), nx1.d(messageObject));
                                    }
                                }
                            }
                            ji7 ji7Var4 = gj7Var.d;
                            if (!ji7Var4.i && ji7Var4.d != null && ji7Var4.e >= 0 && aj7Var.d(eg2Var) && !ui7Var.w()) {
                                ji7 ji7Var5 = gj7Var.d;
                                ui7Var.Z(eg2Var, ji7Var5.e, ji7Var5.f);
                                if (aj7Var.f0) {
                                    aj7Var.P = D(eg2Var, gj7Var.d.e, false);
                                    aj7Var.Q = D(eg2Var, gj7Var.d.f, true);
                                    aj7Var.R = true;
                                    aj7Var.f0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        eg2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(vp9 vp9Var, int i) {
    }

    private final void F(vp9 vp9Var, int i) {
    }
}
