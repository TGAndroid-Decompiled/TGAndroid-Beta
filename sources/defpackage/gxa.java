package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class gxa implements View.OnClickListener {
    public final byte a;
    public final rxa b;

    public gxa(rxa rxaVar, byte b) {
        this.a = b;
        this.b = rxaVar;
    }

    @Override
    public final void onClick(View view) {
        TL_stars.StarGift starGift;
        TL_stars.StarGift starGift2;
        TL_stars.StarGift starGift3;
        pxa pxaVar;
        byte b = this.a;
        boolean z = true;
        rxa rxaVar = this.b;
        switch (b) {
            case 0:
                if (rxaVar.Q.getAlpha() >= 1.0f) {
                    rxaVar.h0.run();
                    return;
                }
                return;
            case 1:
                if (rxaVar.Q.getAlpha() >= 1.0f) {
                    rxaVar.h0.run();
                    return;
                }
                return;
            case 2:
                rxaVar.b((hxa) view);
                return;
            case 3:
                rxaVar.b((hxa) view);
                return;
            case 4:
                rxa rxaVar2 = this.b;
                LinearLayout linearLayout = rxaVar2.H;
                pxa[] pxaVarArr = rxaVar2.n;
                if (rxaVar2.getAlpha() >= 1.0f && !rxaVar2.i0) {
                    if (rxaVar2.k0) {
                        rxaVar2.a(rxaVar2.a0, rxaVar2.b0, rxaVar2.c0, rxaVar2.d0);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (pxa pxaVar2 : pxaVarArr) {
                        if (pxaVar2 != null) {
                            TL_stars.StarGift starGift4 = pxaVar2.h;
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
                    if (!arrayList.isEmpty() && rxaVar2.f0 != null) {
                        TextView textView = rxaVar2.L;
                        rxaVar2.i0 = true;
                        rxaVar2.k0 = false;
                        ni5 ni5Var = rxaVar2.U;
                        if (ni5Var != null) {
                            ni5Var.f(true);
                            rxaVar2.U = null;
                        }
                        textView.setText("");
                        rxaVar2.M.setText(xd6.a0(null, null, 2131749714, cc.I0(rxaVar2.getGiftsSuccessChance())));
                        for (int i = 0; i < pxaVarArr.length; i++) {
                            pxa pxaVar3 = pxaVarArr[i];
                            if (pxaVar3 != null) {
                                pxaVar3.setClickable(false);
                                pxa pxaVar4 = pxaVarArr[i];
                                TL_stars.StarGift starGift5 = pxaVar4.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 == null) {
                                    pxaVar4.animate().alpha(0.0f).start();
                                }
                            }
                        }
                        int i2 = 0;
                        while (true) {
                            if (i2 < pxaVarArr.length) {
                                pxa pxaVar5 = pxaVarArr[i2];
                                if (pxaVar5 != null) {
                                    TL_stars.StarGift starGift6 = pxaVar5.h;
                                    if (starGift6 != null) {
                                        starGift2 = starGift6;
                                    } else {
                                        starGift2 = null;
                                    }
                                    if (starGift2 != null) {
                                        if (starGift6 == null) {
                                            starGift6 = null;
                                        }
                                        textView.setText(starGift6.title + " #" + xd6.E(starGift6.num, ','));
                                    }
                                }
                                i2++;
                            }
                        }
                        rxaVar2.R.animate().alpha(0.0f).start();
                        linearLayout.animate().alpha(0.0f).start();
                        rxaVar2.S.animate().alpha(1.0f).start();
                        rxaVar2.Q.animate().alpha(0.25f).start();
                        rxaVar2.K.d();
                        ArrayList arrayList2 = new ArrayList();
                        for (pxa pxaVar6 : pxaVarArr) {
                            TL_stars.StarGift starGift7 = pxaVar6.h;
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
                        rxaVar2.f0.a(arrayList2, new sc7(rxaVar2, arrayList2, (byte) 12), new lqa(rxaVar2, (byte) 6));
                        return;
                    }
                    hl.C3(linearLayout);
                    return;
                }
                return;
            default:
                pxa pxaVar7 = (pxa) view;
                TL_stars.StarGift starGift8 = pxaVar7.h;
                if (starGift8 == null) {
                    starGift8 = null;
                }
                if (starGift8 != null && !pxaVar7.n) {
                    pxaVar7.a(null, true);
                    rxaVar.d(true);
                    return;
                }
                int i3 = 0;
                while (true) {
                    pxa[] pxaVarArr2 = rxaVar.n;
                    if (i3 < pxaVarArr2.length && (pxaVar = pxaVarArr2[i3]) != view) {
                        if (pxaVar != null) {
                            TL_stars.StarGift starGift9 = pxaVar.h;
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
                rxaVar.g0.a(new wu9(rxaVar, pxaVar7, (byte) 11), Boolean.valueOf(z));
                return;
        }
    }
}
