package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class kya implements View.OnClickListener {
    public final byte a;
    public final vya b;

    public kya(vya vyaVar, byte b) {
        this.a = b;
        this.b = vyaVar;
    }

    @Override
    public final void onClick(View view) {
        TL_stars.StarGift starGift;
        TL_stars.StarGift starGift2;
        TL_stars.StarGift starGift3;
        tya tyaVar;
        byte b = this.a;
        boolean z = true;
        vya vyaVar = this.b;
        switch (b) {
            case 0:
                if (vyaVar.Q.getAlpha() >= 1.0f) {
                    vyaVar.h0.run();
                    return;
                }
                return;
            case 1:
                if (vyaVar.Q.getAlpha() >= 1.0f) {
                    vyaVar.h0.run();
                    return;
                }
                return;
            case 2:
                vyaVar.b((lya) view);
                return;
            case 3:
                vyaVar.b((lya) view);
                return;
            case 4:
                vya vyaVar2 = this.b;
                LinearLayout linearLayout = vyaVar2.H;
                tya[] tyaVarArr = vyaVar2.n;
                if (vyaVar2.getAlpha() >= 1.0f && !vyaVar2.i0) {
                    if (vyaVar2.k0) {
                        vyaVar2.a(vyaVar2.a0, vyaVar2.b0, vyaVar2.c0, vyaVar2.d0);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (tya tyaVar2 : tyaVarArr) {
                        if (tyaVar2 != null) {
                            TL_stars.StarGift starGift4 = tyaVar2.h;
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
                    if (!arrayList.isEmpty() && vyaVar2.f0 != null) {
                        TextView textView = vyaVar2.L;
                        vyaVar2.i0 = true;
                        vyaVar2.k0 = false;
                        lj5 lj5Var = vyaVar2.U;
                        if (lj5Var != null) {
                            lj5Var.f(true);
                            vyaVar2.U = null;
                        }
                        textView.setText("");
                        vyaVar2.M.setText(ve6.a0(null, null, 2131749714, bc.I0(vyaVar2.getGiftsSuccessChance())));
                        for (int i = 0; i < tyaVarArr.length; i++) {
                            tya tyaVar3 = tyaVarArr[i];
                            if (tyaVar3 != null) {
                                tyaVar3.setClickable(false);
                                tya tyaVar4 = tyaVarArr[i];
                                TL_stars.StarGift starGift5 = tyaVar4.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 == null) {
                                    tyaVar4.animate().alpha(0.0f).start();
                                }
                            }
                        }
                        int i2 = 0;
                        while (true) {
                            if (i2 < tyaVarArr.length) {
                                tya tyaVar5 = tyaVarArr[i2];
                                if (tyaVar5 != null) {
                                    TL_stars.StarGift starGift6 = tyaVar5.h;
                                    if (starGift6 != null) {
                                        starGift2 = starGift6;
                                    } else {
                                        starGift2 = null;
                                    }
                                    if (starGift2 != null) {
                                        if (starGift6 == null) {
                                            starGift6 = null;
                                        }
                                        textView.setText(starGift6.title + " #" + ve6.E(starGift6.num, ','));
                                    }
                                }
                                i2++;
                            }
                        }
                        vyaVar2.R.animate().alpha(0.0f).start();
                        linearLayout.animate().alpha(0.0f).start();
                        vyaVar2.S.animate().alpha(1.0f).start();
                        vyaVar2.Q.animate().alpha(0.25f).start();
                        vyaVar2.K.d();
                        ArrayList arrayList2 = new ArrayList();
                        for (tya tyaVar6 : tyaVarArr) {
                            TL_stars.StarGift starGift7 = tyaVar6.h;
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
                        vyaVar2.f0.a(arrayList2, new td7(vyaVar2, arrayList2, (byte) 12), new hoa(vyaVar2, (byte) 8));
                        return;
                    }
                    gl.C3(linearLayout);
                    return;
                }
                return;
            default:
                tya tyaVar7 = (tya) view;
                TL_stars.StarGift starGift8 = tyaVar7.h;
                if (starGift8 == null) {
                    starGift8 = null;
                }
                if (starGift8 != null && !tyaVar7.n) {
                    tyaVar7.a(null, true);
                    vyaVar.d(true);
                    return;
                }
                int i3 = 0;
                while (true) {
                    tya[] tyaVarArr2 = vyaVar.n;
                    if (i3 < tyaVarArr2.length && (tyaVar = tyaVarArr2[i3]) != view) {
                        if (tyaVar != null) {
                            TL_stars.StarGift starGift9 = tyaVar.h;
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
                vyaVar.g0.a(new yv9(vyaVar, tyaVar7, (byte) 11), Boolean.valueOf(z));
                return;
        }
    }
}
