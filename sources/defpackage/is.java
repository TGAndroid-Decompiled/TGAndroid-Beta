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
public final class is extends mf9 {
    public final byte c;
    public final Object d;

    public is(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(vd2 vd2Var, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        CharSequence charSequence;
        int lineTop;
        float r;
        na7 na7Var;
        int lineTop2;
        if (vd2Var != null) {
            ce2 ce2Var = vd2Var.xb;
            pa7 messageObject = vd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.y2 != null) {
                    vd2Var.T2(true);
                    bt9 bt9Var = messageObject.y2;
                    ArrayList arrayList2 = bt9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) bt9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((zub) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                int y = ((zub) arrayList2.get(size)).getY() + vd2Var.t0;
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
                    if (!TextUtils.isEmpty(messageObject.z) && (na7Var = vd2Var.o3) != null) {
                        i2 = (int) vd2Var.v3;
                        charSequence = messageObject.z;
                        arrayList = na7Var.f;
                    } else {
                        vd2Var.T2(true);
                        int i3 = vd2Var.t0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.B2;
                        if (vd2Var.u1) {
                            i2 = op9.w(10.0f, vd2Var.V1, i3);
                        } else {
                            i2 = i3;
                        }
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ma7 ma7Var = (ma7) arrayList.get(i4);
                            StaticLayout staticLayout = ma7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i5 = ma7Var.n;
                            if (i > i5) {
                                if (i - i5 > charSequence3.length() - 1) {
                                    r = i2 + ((int) (ma7Var.r(arrayList, ce2Var) + ma7Var.f + ma7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - ma7Var.n);
                                    if (z) {
                                        lineTop = staticLayout.getLineBottom(lineForOffset2);
                                    } else {
                                        lineTop = staticLayout.getLineTop(lineForOffset2);
                                    }
                                    r = lineTop + ma7Var.r(arrayList, ce2Var) + i2 + ma7Var.f;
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
                ra7 ra7Var = ((lb7) obj).r;
                if (ra7Var == null) {
                    return 0;
                }
                return ra7Var.f.size();
            default:
                return ((ac8) obj).f.size();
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
    public final void t(defpackage.ig9 r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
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
                lsVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                linearLayout.addView(lsVar, k1f.r(58, 58, 1));
                TextView textView = new TextView(context);
                linearLayout.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(nwb.x0(null, nwb.G6, false));
                linearLayout.addView(textView, k1f.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, bm.M(0.5f)));
                paint2.setColor(-1);
                return new ig9(linearLayout);
            case 1:
                sc0 sc0Var = (sc0) obj;
                return new ig9(new tc0(sc0Var.l3, sc0Var.getContext()));
            case 2:
                return new ig9(new s91((v91) obj, viewGroup.getContext()));
            case 3:
                return new ig9(((y72) obj).M);
            case 4:
                return new ig9(new wb((byte) 7, ((t92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                lb7 lb7Var = (lb7) obj;
                rb7 rb7Var = lb7Var.d0;
                jb7 jb7Var = new jb7(this, context2, rb7Var.x, lb7Var.K, rb7Var.G);
                jb7Var.setClipChildren(false);
                jb7Var.setClipToPadding(false);
                jb7Var.setDelegate(new kb7(this));
                return new ig9(jb7Var);
            default:
                ic6 ic6Var = new ic6(viewGroup.getContext(), null);
                ic6Var.setGravity(17);
                ic6Var.setTypeface(bm.o());
                ic6Var.setTextSize(1, 14.0f);
                ic6Var.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
                ic6Var.setEllipsize(TextUtils.TruncateAt.END);
                ic6Var.setSingleLine();
                ic6Var.setMaxLines(1);
                ic6Var.setLayoutParams(new uf9(-2, bm.M(28.0f)));
                w7f.b(ic6Var, 0.075f, 1.4f);
                return new ig9(ic6Var);
        }
    }

    @Override
    public final void y(ig9 ig9Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int[] f;
        switch (this.c) {
            case 5:
                lb7 lb7Var = (lb7) this.d;
                fb7 fb7Var = lb7Var.e;
                rb7 rb7Var = lb7Var.d0;
                if (lb7Var.r != null && (i = lb7Var.a) != 1) {
                    View view = ig9Var.a;
                    if (view instanceof vd2) {
                        vd2 vd2Var = (vd2) view;
                        if (i == 0) {
                            ka7 c = lb7Var.c(vd2Var.getMessageObject());
                            if (c == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            vd2Var.setDrawSelectionBackground(z);
                            if (c == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            vd2Var.l3(true, z2, false);
                            ta7 ta7Var = rb7Var.d;
                            if (!ta7Var.i && ta7Var.d != null && lb7Var.d(vd2Var)) {
                                pa7 messageObject = vd2Var.getMessageObject();
                                ta7 ta7Var2 = rb7Var.d;
                                zv1 zv1Var = ta7Var2.d;
                                if (zv1Var.m && messageObject != null && messageObject.y2 != null && ((i2 = ta7Var2.e) < 0 || ta7Var2.f <= i2)) {
                                    String str = zv1Var.i;
                                    if (str == null) {
                                        f = null;
                                    } else {
                                        f = ft9.f(messageObject, str, zv1Var.o);
                                    }
                                    ta7 ta7Var3 = rb7Var.d;
                                    if (f != null) {
                                        ta7Var3.e = f[0];
                                        ta7Var3.f = f[1];
                                    } else {
                                        ta7Var3.e = 0;
                                        ta7Var3.f = Math.min(xi7.s1(rb7Var.x).n4.Y1.f(), zv1.d(messageObject));
                                    }
                                }
                            }
                            ta7 ta7Var4 = rb7Var.d;
                            if (!ta7Var4.i && ta7Var4.d != null && ta7Var4.e >= 0 && lb7Var.d(vd2Var) && !fb7Var.w()) {
                                ta7 ta7Var5 = rb7Var.d;
                                fb7Var.Z(vd2Var, ta7Var5.e, ta7Var5.f);
                                if (lb7Var.c0) {
                                    lb7Var.M = D(vd2Var, rb7Var.d.e, false);
                                    lb7Var.N = D(vd2Var, rb7Var.d.f, true);
                                    lb7Var.O = true;
                                    lb7Var.c0 = false;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        vd2Var.setDrawSelectionBackground(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void E(ig9 ig9Var, int i) {
    }

    private final void F(ig9 ig9Var, int i) {
    }
}
