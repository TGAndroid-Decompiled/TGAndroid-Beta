package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class v96 extends xe9 {
    public final da6 c;

    public v96(da6 da6Var) {
        this.c = da6Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        da6 da6Var = this.c;
        int i = da6Var.Y1;
        if ((i != 11 && i != 34) || da6Var.P1) {
            int i2 = zf9Var.f;
            if (i2 == 1 || i2 == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.b2;
    }

    @Override
    public final int d(int i) {
        int i2;
        da6 da6Var = this.c;
        if (da6Var.c2 == i) {
            return 0;
        }
        if (da6Var.d2 == i) {
            return 2;
        }
        if (da6Var.e2 == i) {
            return 3;
        }
        if (da6Var.h2 == i) {
            return 5;
        }
        if (da6Var.i2 == i) {
            return 6;
        }
        if (da6Var.Q1 == i) {
            return 7;
        }
        if (da6Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = da6Var.l2;
        if (arrayList != null && i >= (i2 = da6Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = da6Var.Y1;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        da6 da6Var = this.c;
        int i2 = da6Var.Y1;
        HashSet hashSet = da6Var.p2;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        mi5 mi5Var = (mi5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) da6Var.q2.get(i - da6Var.f2);
                            String str2 = (String) da6Var.r2.get(i - da6Var.f2);
                            String str3 = chat.title;
                            if (i == da6Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            mi5Var.e(chat, str3, str2, z3);
                            mi5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) da6Var.s2.get(i - da6Var.f2);
                            ArrayList arrayList = da6Var.t2;
                            if (arrayList != null && arrayList.contains(Long.valueOf(user.id))) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                requirementtocontactpremium = new TL_account.requirementToContactPremium();
                            } else {
                                requirementtocontactpremium = null;
                            }
                            mi5Var.S = true;
                            mi5Var.R = requirementtocontactpremium;
                            mi5Var.g();
                            if (z) {
                                d0 = jh6.M0(2131748856, null);
                            } else {
                                d0 = jh6.d0(da6Var.a, user, null, null);
                            }
                            String m = px2.m(0, user.first_name, user.last_name);
                            if (i == da6Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            mi5Var.e(user, m, d0, z3);
                            mi5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                yk5 yk5Var = (yk5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        yk5Var.setText(jh6.M0(2131742268, null));
                        return;
                    } else {
                        yk5Var.setText(jh6.M0(2131748760, null));
                        return;
                    }
                } else if (da6Var.P1) {
                    yk5Var.setText(jh6.M0(2131752368, null));
                    return;
                } else if (da6Var.s2.size() == 1) {
                    yk5Var.setText(jh6.M0(2131752365, null));
                    return;
                } else {
                    yk5Var.setText(jh6.M0(2131752364, null));
                    return;
                }
            }
            int i4 = i - da6Var.k2;
            ArrayList arrayList2 = da6Var.l2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                y96 y96Var = (y96) view;
                x96 x96Var = (x96) da6Var.l2.get(i4);
                sp0 sp0Var = y96Var.c;
                ImageView imageView = y96Var.a;
                kua kuaVar = y96Var.b;
                if (x96Var instanceof w96) {
                    y96Var.f = (w96) x96Var;
                    y96Var.e = null;
                    imageView.setVisibility(8);
                    kuaVar.setVisibility(8);
                    sp0Var.setVisibility(0);
                    kua kuaVar2 = y96Var.d;
                    w96 w96Var = y96Var.f;
                    if (w96Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    kuaVar2.l(jh6.G(w96Var.g, str, new Object[0]), false);
                    return;
                } else if (x96Var != null) {
                    y96Var.f = null;
                    y96Var.e = x96Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(y96Var.e.a);
                    kuaVar.setVisibility(0);
                    x96 x96Var2 = y96Var.e;
                    if (x96Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(y96Var.e.d);
                        sb.append("_");
                        int i5 = y96Var.e.e;
                        jh6.D0();
                        sb.append(jh6.f1(jh6.D0().A.a(i5)));
                        String N0 = jh6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = jh6.N0(y96Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(gp9.l(new StringBuilder(), y96Var.e.e, ""));
                            spannableString.setSpan(new dgc(am.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        kuaVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = jh6.M0(x96Var2.b, null);
                        if (y96Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(y96Var.e.c);
                                spannableString2.setSpan(new dgc(am.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            kuaVar.l(spannableStringBuilder2, false);
                        } else {
                            kuaVar.l(M0, false);
                        }
                    }
                    sp0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) da6Var.Z1.get(i - da6Var.f2);
        mb mbVar = (mb) view;
        TLRPC.Chat currentChannel = mbVar.getCurrentChannel();
        mbVar.a(chat2, false);
        boolean contains = hashSet.contains(chat2);
        if (currentChannel == chat2) {
            z2 = true;
        }
        mbVar.r.a(contains, z2);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ViewGroup mbVar;
        int i2;
        ba6 ba6Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        da6 da6Var = this.c;
        switch (i) {
            case 1:
                mbVar = new mb(context, new u96(this), true, 9);
                ba6Var = mbVar;
                break;
            case 2:
                int i4 = jwb.a7;
                View mkaVar = new mka(context, jwb.w0(i4, da6Var.H0), 0);
                hxb.h(i4, da6Var.H0, mkaVar);
                ba6Var = mkaVar;
                break;
            case 3:
                View yk5Var = new yk5(context);
                yk5Var.setPadding(0, 0, 0, am.M(8.0f));
                ba6Var = yk5Var;
                break;
            case 4:
                View mi5Var = new mi5(1, 0, da6Var.H0, context, false, false);
                int i5 = da6Var.s0;
                mi5Var.setPadding(i5, 0, i5, 0);
                ba6Var = mi5Var;
                break;
            case 5:
                ao4 ao4Var = new ao4(context, null);
                if (da6Var.Y1 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                ao4Var.setViewType(i2);
                ao4Var.setIsSingleCell(true);
                ao4Var.setIgnoreHeightCheck(true);
                ao4Var.setItemsCount(10);
                ba6Var = ao4Var;
                break;
            case 6:
                ba6Var = new n82(da6Var.getContext(), (byte) 11);
                break;
            case 7:
                mbVar = new FrameLayout(da6Var.getContext());
                mbVar.setPadding(am.M(6.0f) + da6Var.s0, 0, am.M(6.0f) + da6Var.s0, 0);
                TextView textView = new TextView(context);
                if (da6Var.H2 == null && ve2.N(da6Var.Z0())) {
                    da6Var.H2 = new s76(this, (byte) 1);
                }
                int M = am.M(18.0f);
                int M2 = am.M(13.0f);
                if (da6Var.H2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, am.M(f), am.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                mbVar.addView(textView, b1f.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = am.M(8.0f);
                int i6 = jwb.e7;
                int w0 = jwb.w0(i6, da6Var.H0);
                int i7 = jwb.i6;
                int o = vo2.o(jwb.w0(i7, da6Var.H0), 76);
                pg0 i0 = jwb.i0(M3, M3, M3, M3, w0, o, o);
                dxb M4 = hxb.M(i6);
                dxb g = hxb.g(i7, 76);
                ewb ewbVar = da6Var.H0;
                textView.setBackground(i0);
                hxb.j(textView, i0, M4, g, ewbVar);
                hxb.X(textView, jwb.G6, da6Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final v96 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        v96 v96Var = this.b;
                        switch (b) {
                            case 0:
                                da6 da6Var2 = v96Var.c;
                                mo0.y0(da6Var2.n1, da6Var2.H0, da6Var2.R1, null);
                                return;
                            case 1:
                                da6 da6Var3 = v96Var.c;
                                am.g(da6Var3.W0());
                                da6Var3.dismiss();
                                return;
                            case 2:
                                am.g(v96Var.c.W0());
                                return;
                            default:
                                da6 da6Var4 = v96Var.c;
                                da6Var4.H2.run();
                                da6Var4.dismiss();
                                return;
                        }
                    }
                });
                if (da6Var.H2 != null) {
                    ImageView imageView = new ImageView(da6Var.getContext());
                    imageView.setImageResource(2131232388);
                    hxb.s(imageView, jwb.j5, da6Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
                    int M5 = am.M(20.0f);
                    int o2 = vo2.o(jwb.w0(i7, da6Var.H0), 76);
                    pg0 i02 = jwb.i0(M5, M5, M5, M5, 0, o2, o2);
                    dxb g2 = hxb.g(i7, 76);
                    ewb ewbVar2 = da6Var.H0;
                    imageView.setBackground(i02);
                    hxb.j(imageView, i02, null, g2, ewbVar2);
                    mbVar.addView(imageView, b1f.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final v96 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            v96 v96Var = this.b;
                            switch (b) {
                                case 0:
                                    da6 da6Var2 = v96Var.c;
                                    mo0.y0(da6Var2.n1, da6Var2.H0, da6Var2.R1, null);
                                    return;
                                case 1:
                                    da6 da6Var3 = v96Var.c;
                                    am.g(da6Var3.W0());
                                    da6Var3.dismiss();
                                    return;
                                case 2:
                                    am.g(v96Var.c.W0());
                                    return;
                                default:
                                    da6 da6Var4 = v96Var.c;
                                    da6Var4.H2.run();
                                    da6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(da6Var.W0());
                textView.setGravity(17);
                ba6Var = mbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(am.M(6.0f) + da6Var.s0, 0, am.M(6.0f) + da6Var.s0, 0);
                linearLayout.setOrientation(1);
                on6 on6Var = new on6(context);
                hc6 hc6Var = new hc6(context, null);
                if (da6Var.d1()) {
                    i3 = 2131753176;
                } else {
                    i3 = 2131753177;
                }
                SpannableStringBuilder V2 = am.V2(jh6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131753175, null));
                spannableStringBuilder.setSpan(new j41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = da6Var.getContext().getResources().getDrawable(2131232069).mutate();
                int i8 = jwb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                wo2 wo2Var = new wo2(0, mutate);
                wo2Var.a(i8);
                wo2Var.c(am.M(18.0f));
                wo2Var.F = am.M(11.0f);
                wo2Var.r = -am.M(5.0f);
                spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
                hc6Var.setText(TextUtils.concat(V2, " ", am.J2(spannableStringBuilder, spannableString, ">")));
                hc6Var.setTextSize(1, 14.0f);
                hc6Var.setLineSpacing(am.M(3.0f), 1.0f);
                ewb ewbVar3 = da6Var.H0;
                if (ewbVar3 instanceof e83) {
                    hxb.X(hc6Var, jwb.y6, ewbVar3);
                } else {
                    hxb.X(hc6Var, jwb.G6, ewbVar3);
                }
                hc6Var.setGravity(1);
                hc6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final v96 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        v96 v96Var = this.b;
                        switch (b) {
                            case 0:
                                da6 da6Var2 = v96Var.c;
                                mo0.y0(da6Var2.n1, da6Var2.H0, da6Var2.R1, null);
                                return;
                            case 1:
                                da6 da6Var3 = v96Var.c;
                                am.g(da6Var3.W0());
                                da6Var3.dismiss();
                                return;
                            case 2:
                                am.g(v96Var.c.W0());
                                return;
                            default:
                                da6 da6Var4 = v96Var.c;
                                da6Var4.H2.run();
                                da6Var4.dismiss();
                                return;
                        }
                    }
                });
                on6Var.setOnClickListener(new tf5(hc6Var, (byte) 20));
                if (da6Var.e1()) {
                    l61 l61Var = new l61(da6Var.H0, context, true);
                    l61Var.i(jh6.M0(2131751726, null), false, true);
                    l61Var.setOnClickListener(new View.OnClickListener(this) {
                        public final v96 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            v96 v96Var = this.b;
                            switch (b) {
                                case 0:
                                    da6 da6Var2 = v96Var.c;
                                    mo0.y0(da6Var2.n1, da6Var2.H0, da6Var2.R1, null);
                                    return;
                                case 1:
                                    da6 da6Var3 = v96Var.c;
                                    am.g(da6Var3.W0());
                                    da6Var3.dismiss();
                                    return;
                                case 2:
                                    am.g(v96Var.c.W0());
                                    return;
                                default:
                                    da6 da6Var4 = v96Var.c;
                                    da6Var4.H2.run();
                                    da6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(da6Var.x2, b1f.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(l61Var, b1f.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, b1f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(da6Var.w2, b1f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(on6Var, b1f.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(hc6Var, b1f.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                ba6Var = linearLayout;
                break;
            case 9:
                ba6Var = new y96(da6Var, context, da6Var.H0);
                break;
            default:
                ba6 ba6Var2 = new ba6(da6Var, context);
                da6Var.U1 = ba6Var2;
                ba6Var = ba6Var2;
                break;
        }
        return xz6.h(ba6Var, ba6Var, -1, -2);
    }
}
