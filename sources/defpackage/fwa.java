package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class fwa implements View.OnClickListener {
    public final byte a;
    public final rwa b;

    public fwa(rwa rwaVar, byte b) {
        this.a = b;
        this.b = rwaVar;
    }

    @Override
    public final void onClick(View view) {
        TL_stars.StarGift starGift;
        TL_stars.StarGift starGift2;
        TL_stars.StarGift starGift3;
        pwa pwaVar;
        byte b = this.a;
        boolean z = true;
        rwa rwaVar = this.b;
        switch (b) {
            case 0:
                if (rwaVar.Q.getAlpha() >= 1.0f) {
                    rwaVar.h0.run();
                    return;
                }
                return;
            case 1:
                if (rwaVar.Q.getAlpha() >= 1.0f) {
                    rwaVar.h0.run();
                    return;
                }
                return;
            case 2:
                rwaVar.b((hwa) view);
                return;
            case 3:
                rwaVar.b((hwa) view);
                return;
            case 4:
                rwa rwaVar2 = this.b;
                LinearLayout linearLayout = rwaVar2.H;
                pwa[] pwaVarArr = rwaVar2.n;
                if (rwaVar2.getAlpha() >= 1.0f && !rwaVar2.i0) {
                    if (rwaVar2.k0) {
                        rwaVar2.a(rwaVar2.a0, rwaVar2.b0, rwaVar2.c0, rwaVar2.d0);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (pwa pwaVar2 : pwaVarArr) {
                        if (pwaVar2 != null) {
                            TL_stars.StarGift starGift4 = pwaVar2.h;
                            if (starGift4 != null) {
                                starGift3 = starGift4;
                            } else {
                                starGift3 = null;
                            }
                            if (starGift3 != null) {
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                arrayList.add(starGift4);
                            }
                        }
                    }
                    if (!arrayList.isEmpty() && rwaVar2.f0 != null) {
                        TextView textView = rwaVar2.L;
                        rwaVar2.i0 = true;
                        rwaVar2.k0 = false;
                        ei5 ei5Var = rwaVar2.U;
                        if (ei5Var != null) {
                            ei5Var.f(true);
                            rwaVar2.U = null;
                        }
                        textView.setText("");
                        rwaVar2.M.setText(nd6.a0(null, null, 2131749690, cc.J0(rwaVar2.getGiftsSuccessChance())));
                        for (int i = 0; i < pwaVarArr.length; i++) {
                            pwa pwaVar3 = pwaVarArr[i];
                            if (pwaVar3 != null) {
                                pwaVar3.setClickable(false);
                                pwa pwaVar4 = pwaVarArr[i];
                                TL_stars.StarGift starGift5 = pwaVar4.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 == null) {
                                    pwaVar4.animate().alpha(0.0f).start();
                                }
                            }
                        }
                        int i2 = 0;
                        while (true) {
                            if (i2 < pwaVarArr.length) {
                                pwa pwaVar5 = pwaVarArr[i2];
                                if (pwaVar5 != null) {
                                    TL_stars.StarGift starGift6 = pwaVar5.h;
                                    if (starGift6 != null) {
                                        starGift2 = starGift6;
                                    } else {
                                        starGift2 = null;
                                    }
                                    if (starGift2 != null) {
                                        if (starGift6 == null) {
                                            starGift6 = null;
                                        }
                                        textView.setText(starGift6.title + " #" + nd6.E(starGift6.num, ','));
                                    }
                                }
                                i2++;
                            }
                        }
                        rwaVar2.R.animate().alpha(0.0f).start();
                        linearLayout.animate().alpha(0.0f).start();
                        rwaVar2.S.animate().alpha(1.0f).start();
                        rwaVar2.Q.animate().alpha(0.25f).start();
                        rwaVar2.K.d();
                        ArrayList arrayList2 = new ArrayList();
                        for (pwa pwaVar6 : pwaVarArr) {
                            TL_stars.StarGift starGift7 = pwaVar6.h;
                            if (starGift7 != null) {
                                starGift = starGift7;
                            } else {
                                starGift = null;
                            }
                            if (starGift != null) {
                                if (starGift7 == null) {
                                    starGift7 = null;
                                }
                                arrayList2.add(starGift7);
                            }
                        }
                        rwaVar2.f0.a(arrayList2, new yb7(rwaVar2, arrayList2, (byte) 13), new mma(rwaVar2, (byte) 7));
                        return;
                    }
                    hm.B3(linearLayout);
                    return;
                }
                return;
            default:
                pwa pwaVar7 = (pwa) view;
                TL_stars.StarGift starGift8 = pwaVar7.h;
                if (starGift8 == null) {
                    starGift8 = null;
                }
                if (starGift8 != null && !pwaVar7.n) {
                    pwaVar7.a(null, true);
                    rwaVar.d(true);
                    return;
                }
                int i3 = 0;
                while (true) {
                    pwa[] pwaVarArr2 = rwaVar.n;
                    if (i3 < pwaVarArr2.length && (pwaVar = pwaVarArr2[i3]) != view) {
                        if (pwaVar != null) {
                            TL_stars.StarGift starGift9 = pwaVar.h;
                            if (starGift9 == null) {
                                starGift9 = null;
                            }
                            if (starGift9 != null) {
                                z = false;
                            }
                        }
                        i3++;
                    }
                }
                rwaVar.g0.a(new xt9(rwaVar, pwaVar7, (byte) 11), Boolean.valueOf(z));
                return;
        }
    }
}
