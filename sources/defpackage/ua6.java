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
public final class ua6 extends dg9 {
    public final cb6 c;

    public ua6(cb6 cb6Var) {
        this.c = cb6Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        cb6 cb6Var = this.c;
        int i = cb6Var.Y1;
        if ((i != 11 && i != 34) || cb6Var.P1) {
            int i2 = fh9Var.f;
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
        cb6 cb6Var = this.c;
        if (cb6Var.c2 == i) {
            return 0;
        }
        if (cb6Var.d2 == i) {
            return 2;
        }
        if (cb6Var.e2 == i) {
            return 3;
        }
        if (cb6Var.h2 == i) {
            return 5;
        }
        if (cb6Var.i2 == i) {
            return 6;
        }
        if (cb6Var.Q1 == i) {
            return 7;
        }
        if (cb6Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = cb6Var.l2;
        if (arrayList != null && i >= (i2 = cb6Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = cb6Var.Y1;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        cb6 cb6Var = this.c;
        int i2 = cb6Var.Y1;
        HashSet hashSet = cb6Var.p2;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        kj5 kj5Var = (kj5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) cb6Var.q2.get(i - cb6Var.f2);
                            String str2 = (String) cb6Var.r2.get(i - cb6Var.f2);
                            String str3 = chat.title;
                            if (i == cb6Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            kj5Var.e(chat, str3, str2, z3);
                            kj5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) cb6Var.s2.get(i - cb6Var.f2);
                            ArrayList arrayList = cb6Var.t2;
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
                            kj5Var.S = true;
                            kj5Var.R = requirementtocontactpremium;
                            kj5Var.g();
                            if (z) {
                                d0 = ii6.M0(2131748847, null);
                            } else {
                                d0 = ii6.d0(cb6Var.a, user, null, null);
                            }
                            String m = by2.m(0, user.first_name, user.last_name);
                            if (i == cb6Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            kj5Var.e(user, m, d0, z3);
                            kj5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                wl5 wl5Var = (wl5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        wl5Var.setText(ii6.M0(2131742248, null));
                        return;
                    } else {
                        wl5Var.setText(ii6.M0(2131748751, null));
                        return;
                    }
                } else if (cb6Var.P1) {
                    wl5Var.setText(ii6.M0(2131752368, null));
                    return;
                } else if (cb6Var.s2.size() == 1) {
                    wl5Var.setText(ii6.M0(2131752365, null));
                    return;
                } else {
                    wl5Var.setText(ii6.M0(2131752364, null));
                    return;
                }
            }
            int i4 = i - cb6Var.k2;
            ArrayList arrayList2 = cb6Var.l2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                xa6 xa6Var = (xa6) view;
                wa6 wa6Var = (wa6) cb6Var.l2.get(i4);
                sp0 sp0Var = xa6Var.c;
                ImageView imageView = xa6Var.a;
                wva wvaVar = xa6Var.b;
                if (wa6Var instanceof va6) {
                    xa6Var.f = (va6) wa6Var;
                    xa6Var.e = null;
                    imageView.setVisibility(8);
                    wvaVar.setVisibility(8);
                    sp0Var.setVisibility(0);
                    wva wvaVar2 = xa6Var.d;
                    va6 va6Var = xa6Var.f;
                    if (va6Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    wvaVar2.l(ii6.G(va6Var.g, str, new Object[0]), false);
                    return;
                } else if (wa6Var != null) {
                    xa6Var.f = null;
                    xa6Var.e = wa6Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(xa6Var.e.a);
                    wvaVar.setVisibility(0);
                    wa6 wa6Var2 = xa6Var.e;
                    if (wa6Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(xa6Var.e.d);
                        sb.append("_");
                        int i5 = xa6Var.e.e;
                        ii6.D0();
                        sb.append(ii6.f1(ii6.D0().A.a(i5)));
                        String N0 = ii6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = ii6.N0(xa6Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(qs9.k(new StringBuilder(), xa6Var.e.e, ""));
                            spannableString.setSpan(new fic(bm.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        wvaVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = ii6.M0(wa6Var2.b, null);
                        if (xa6Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(xa6Var.e.c);
                                spannableString2.setSpan(new fic(bm.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            wvaVar.l(spannableStringBuilder2, false);
                        } else {
                            wvaVar.l(M0, false);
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
        TLRPC.Chat chat2 = (TLRPC.Chat) cb6Var.Z1.get(i - cb6Var.f2);
        nb nbVar = (nb) view;
        TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
        nbVar.a(chat2, false);
        boolean contains = hashSet.contains(chat2);
        if (currentChannel == chat2) {
            z2 = true;
        }
        nbVar.r.a(contains, z2);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbVar;
        int i2;
        ab6 ab6Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        cb6 cb6Var = this.c;
        switch (i) {
            case 1:
                nbVar = new nb(context, new ta6(this), true, 9);
                ab6Var = nbVar;
                break;
            case 2:
                int i4 = eyb.U6;
                View amaVar = new ama(context, eyb.u0(i4, cb6Var.H0), 0);
                gzb.h(i4, cb6Var.H0, amaVar);
                ab6Var = amaVar;
                break;
            case 3:
                View wl5Var = new wl5(context);
                wl5Var.setPadding(0, 0, 0, bm.M(8.0f));
                ab6Var = wl5Var;
                break;
            case 4:
                View kj5Var = new kj5(1, 0, cb6Var.H0, context, false, false);
                int i5 = cb6Var.s0;
                kj5Var.setPadding(i5, 0, i5, 0);
                ab6Var = kj5Var;
                break;
            case 5:
                ro4 ro4Var = new ro4(context, null);
                if (cb6Var.Y1 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                ro4Var.setViewType(i2);
                ro4Var.setIsSingleCell(true);
                ro4Var.setIgnoreHeightCheck(true);
                ro4Var.setItemsCount(10);
                ab6Var = ro4Var;
                break;
            case 6:
                ab6Var = new n82(cb6Var.getContext(), (byte) 11);
                break;
            case 7:
                nbVar = new FrameLayout(cb6Var.getContext());
                nbVar.setPadding(bm.M(6.0f) + cb6Var.s0, 0, bm.M(6.0f) + cb6Var.s0, 0);
                TextView textView = new TextView(context);
                if (cb6Var.H2 == null && bf2.N(cb6Var.Z0())) {
                    cb6Var.H2 = new g86(this, (byte) 2);
                }
                int M = bm.M(18.0f);
                int M2 = bm.M(13.0f);
                if (cb6Var.H2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, bm.M(f), bm.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                nbVar.addView(textView, j3f.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = bm.M(8.0f);
                int i6 = eyb.Y6;
                int u0 = eyb.u0(i6, cb6Var.H0);
                int i7 = eyb.c6;
                int o = hp2.o(eyb.u0(i7, cb6Var.H0), 76);
                xv9 g0 = eyb.g0(M3, M3, M3, M3, u0, o, o);
                czb M4 = gzb.M(i6);
                czb g = gzb.g(i7, 76);
                ayb aybVar = cb6Var.H0;
                textView.setBackground(g0);
                gzb.j(textView, g0, M4, g, aybVar);
                gzb.X(textView, eyb.A6, cb6Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final ua6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ua6 ua6Var = this.b;
                        switch (b) {
                            case 0:
                                cb6 cb6Var2 = ua6Var.c;
                                mo0.y0(cb6Var2.n1, cb6Var2.H0, cb6Var2.R1, null);
                                return;
                            case 1:
                                cb6 cb6Var3 = ua6Var.c;
                                bm.g(cb6Var3.W0());
                                cb6Var3.dismiss();
                                return;
                            case 2:
                                bm.g(ua6Var.c.W0());
                                return;
                            default:
                                cb6 cb6Var4 = ua6Var.c;
                                cb6Var4.H2.run();
                                cb6Var4.dismiss();
                                return;
                        }
                    }
                });
                if (cb6Var.H2 != null) {
                    ImageView imageView = new ImageView(cb6Var.getContext());
                    imageView.setImageResource(2131232388);
                    gzb.s(imageView, eyb.d5, cb6Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    int M5 = bm.M(20.0f);
                    int o2 = hp2.o(eyb.u0(i7, cb6Var.H0), 76);
                    xv9 g02 = eyb.g0(M5, M5, M5, M5, 0, o2, o2);
                    czb g2 = gzb.g(i7, 76);
                    ayb aybVar2 = cb6Var.H0;
                    imageView.setBackground(g02);
                    gzb.j(imageView, g02, null, g2, aybVar2);
                    nbVar.addView(imageView, j3f.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final ua6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ua6 ua6Var = this.b;
                            switch (b) {
                                case 0:
                                    cb6 cb6Var2 = ua6Var.c;
                                    mo0.y0(cb6Var2.n1, cb6Var2.H0, cb6Var2.R1, null);
                                    return;
                                case 1:
                                    cb6 cb6Var3 = ua6Var.c;
                                    bm.g(cb6Var3.W0());
                                    cb6Var3.dismiss();
                                    return;
                                case 2:
                                    bm.g(ua6Var.c.W0());
                                    return;
                                default:
                                    cb6 cb6Var4 = ua6Var.c;
                                    cb6Var4.H2.run();
                                    cb6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(cb6Var.W0());
                textView.setGravity(17);
                ab6Var = nbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(bm.M(6.0f) + cb6Var.s0, 0, bm.M(6.0f) + cb6Var.s0, 0);
                linearLayout.setOrientation(1);
                mo6 mo6Var = new mo6(context);
                gd6 gd6Var = new gd6(context, null);
                if (cb6Var.d1()) {
                    i3 = 2131753176;
                } else {
                    i3 = 2131753177;
                }
                SpannableStringBuilder V2 = bm.V2(ii6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131753175, null));
                spannableStringBuilder.setSpan(new j41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = cb6Var.getContext().getResources().getDrawable(2131232069).mutate();
                int i8 = eyb.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                ip2 ip2Var = new ip2(0, mutate);
                ip2Var.a(i8);
                ip2Var.c(bm.M(18.0f));
                ip2Var.F = bm.M(11.0f);
                ip2Var.r = -bm.M(5.0f);
                spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
                gd6Var.setText(TextUtils.concat(V2, " ", bm.J2(spannableStringBuilder, spannableString, ">")));
                gd6Var.setTextSize(1, 14.0f);
                gd6Var.setLineSpacing(bm.M(3.0f), 1.0f);
                ayb aybVar3 = cb6Var.H0;
                if (aybVar3 instanceof s83) {
                    gzb.X(gd6Var, eyb.s6, aybVar3);
                } else {
                    gzb.X(gd6Var, eyb.A6, aybVar3);
                }
                gd6Var.setGravity(1);
                gd6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final ua6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ua6 ua6Var = this.b;
                        switch (b) {
                            case 0:
                                cb6 cb6Var2 = ua6Var.c;
                                mo0.y0(cb6Var2.n1, cb6Var2.H0, cb6Var2.R1, null);
                                return;
                            case 1:
                                cb6 cb6Var3 = ua6Var.c;
                                bm.g(cb6Var3.W0());
                                cb6Var3.dismiss();
                                return;
                            case 2:
                                bm.g(ua6Var.c.W0());
                                return;
                            default:
                                cb6 cb6Var4 = ua6Var.c;
                                cb6Var4.H2.run();
                                cb6Var4.dismiss();
                                return;
                        }
                    }
                });
                mo6Var.setOnClickListener(new rg5(gd6Var, (byte) 20));
                if (cb6Var.e1()) {
                    o61 o61Var = new o61(cb6Var.H0, context, true);
                    o61Var.i(ii6.M0(2131751726, null), false, true);
                    o61Var.setOnClickListener(new View.OnClickListener(this) {
                        public final ua6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ua6 ua6Var = this.b;
                            switch (b) {
                                case 0:
                                    cb6 cb6Var2 = ua6Var.c;
                                    mo0.y0(cb6Var2.n1, cb6Var2.H0, cb6Var2.R1, null);
                                    return;
                                case 1:
                                    cb6 cb6Var3 = ua6Var.c;
                                    bm.g(cb6Var3.W0());
                                    cb6Var3.dismiss();
                                    return;
                                case 2:
                                    bm.g(ua6Var.c.W0());
                                    return;
                                default:
                                    cb6 cb6Var4 = ua6Var.c;
                                    cb6Var4.H2.run();
                                    cb6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(cb6Var.x2, j3f.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(o61Var, j3f.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, j3f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(cb6Var.w2, j3f.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(mo6Var, j3f.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(gd6Var, j3f.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                ab6Var = linearLayout;
                break;
            case 9:
                ab6Var = new xa6(cb6Var, context, cb6Var.H0);
                break;
            default:
                ab6 ab6Var2 = new ab6(cb6Var, context);
                cb6Var.U1 = ab6Var2;
                ab6Var = ab6Var2;
                break;
        }
        return e37.h(ab6Var, ab6Var, -1, -2);
    }
}
