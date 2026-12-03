package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class li1 extends lc9 {
    public final yi1 c;

    public li1(yi1 yi1Var) {
        this.c = yi1Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i != 5 && i != 6) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.c.S;
    }

    @Override
    public final int d(int i) {
        yi1 yi1Var = this.c;
        if (i == yi1Var.T) {
            return 0;
        }
        if (i == yi1Var.X) {
            return 2;
        }
        if (i == yi1Var.a0) {
            return 1;
        }
        if (i == yi1Var.U) {
            return 3;
        }
        if (i == yi1Var.c0) {
            return 4;
        }
        if (i != yi1Var.V && i != yi1Var.d0 && i != yi1Var.g0 && i != yi1Var.i0 && i != yi1Var.k0) {
            if (i != yi1Var.Y && i != yi1Var.f0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        yi1 yi1Var = this.c;
        long j = yi1Var.a;
        int i7 = pd9Var.f;
        View view = pd9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                grb grbVar = (grb) view;
                                grbVar.setFixedSize(0);
                                if (i == yi1Var.b0) {
                                    grbVar.setFixedSize(12);
                                    grbVar.setText("");
                                    return;
                                } else if (i == yi1Var.W) {
                                    grbVar.setText(qf6.M0(2131752268, null));
                                    return;
                                } else if (i == yi1Var.Z) {
                                    grbVar.setText(qf6.M0(yi1Var.R0(), null));
                                    return;
                                } else if (i == yi1Var.e0) {
                                    grbVar.setText(qf6.M0(yi1Var.O0(), null));
                                    return;
                                } else if (i == yi1Var.h0) {
                                    grbVar.setText(qf6.M0(yi1Var.I0(), null));
                                    return;
                                } else if (i == yi1Var.j0) {
                                    grbVar.setText(qf6.M0(yi1Var.E0(), null));
                                    return;
                                } else if (i == yi1Var.l0) {
                                    grbVar.setText(qf6.M0(yi1Var.P0(), null));
                                    return;
                                } else if (i == 0) {
                                    grbVar.setText("");
                                    grbVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        mi1 mi1Var = (mi1) view;
                        mi1Var.e = false;
                        ura uraVar = mi1Var.a;
                        mi1Var.setWillNotDraw(true);
                        if (i == yi1Var.V) {
                            i6 = ((e) yi1Var).currentAccount;
                            mi1Var.a(i6, yi1Var.f, true);
                            uraVar.l(qf6.M0(2131752267, null), false);
                            if (yi1Var.b < yi1Var.getMessagesController().n4.f2.f()) {
                                mi1Var.e(yi1Var.getMessagesController().n4.f2.f());
                            } else {
                                mi1Var.e(0);
                            }
                            mi1Var.c(yi1Var.n, false, false);
                            return;
                        } else if (i == yi1Var.d0) {
                            i5 = ((e) yi1Var).currentAccount;
                            mi1Var.a(i5, yi1Var.s, false);
                            uraVar.l(qf6.M0(2131752281, null), false);
                            if (yi1Var.f0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            mi1Var.e = z;
                            mi1Var.setWillNotDraw(!z);
                            if (yi1Var.b < yi1Var.N0()) {
                                mi1Var.e(yi1Var.N0());
                            } else {
                                mi1Var.e(0);
                            }
                            mi1Var.c(yi1Var.x, false, false);
                            return;
                        } else if (i == yi1Var.g0) {
                            i4 = ((e) yi1Var).currentAccount;
                            mi1Var.a(i4, yi1Var.s, false);
                            uraVar.l(qf6.M0(yi1Var.K0(), null), false);
                            if (yi1Var.b < yi1Var.J0()) {
                                mi1Var.e(yi1Var.J0());
                            } else {
                                mi1Var.e(0);
                            }
                            mi1Var.c(vh3.f(yi1Var.E), vh3.A(yi1Var.E), false);
                            return;
                        } else if (i == yi1Var.i0) {
                            i3 = ((e) yi1Var).currentAccount;
                            mi1Var.a(i3, yi1Var.s, false);
                            uraVar.l(qf6.M0(yi1Var.F0(), null), false);
                            if (yi1Var.b < yi1Var.L0()) {
                                mi1Var.e(yi1Var.L0());
                            } else {
                                mi1Var.e(0);
                            }
                            TLRPC.ChatFull N0 = yi1Var.getMessagesController().N0(-j);
                            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                                mi1Var.c(yi1Var.H0(stickerSet2), false, false);
                                return;
                            } else {
                                mi1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == yi1Var.k0) {
                            uraVar.l(qf6.M0(yi1Var.Q0(), null), false);
                            mi1Var.e(0);
                            TLRPC.ChatFull N02 = yi1Var.getMessagesController().N0(-j);
                            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                                mi1Var.d(yi1Var.G0(stickerSet));
                                return;
                            } else {
                                mi1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    qqb qqbVar = (qqb) view;
                    if (i == yi1Var.f0) {
                        qqbVar.k(qf6.M0(2131752286, null), false);
                        return;
                    }
                    qqbVar.k(qf6.M0(yi1Var.T0(), null), false);
                    if (yi1Var.b < yi1Var.D0()) {
                        qqbVar.j(yi1Var.D0());
                        return;
                    } else {
                        qqbVar.j(0);
                        return;
                    }
                }
                ((d98) view).a(yi1Var.s, false);
                return;
            }
            ((pi1) view).a(yi1Var.f, false);
            return;
        }
        ri1 ri1Var = (ri1) view;
        l88 l88Var = ri1Var.a;
        qi1 qi1Var = ri1Var.b;
        i2 = ((e) yi1Var).currentAccount;
        l88Var.b(i2, yi1Var.s, false);
        qi1Var.b(yi1Var.s, false);
        qi1Var.d(yi1Var.x, false, false);
        qi1Var.setForum(yi1Var.V0());
        qi1Var.e(vh3.f(yi1Var.E), false, false);
        qi1Var.a(yi1Var.f);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar;
        stb stbVar2;
        stb stbVar3;
        int i2;
        stb stbVar4;
        int i3;
        stb stbVar5;
        wi1 wi1Var;
        stb stbVar6;
        int i4;
        stb stbVar7;
        so5 so5Var;
        stb stbVar8;
        int i5;
        yi1 yi1Var = this.c;
        if (i == 0) {
            Activity parentActivity = yi1Var.getParentActivity();
            so5Var = ((e) yi1Var).parentLayout;
            int M0 = yi1Var.M0();
            long j = yi1Var.a;
            stbVar8 = ((e) yi1Var).resourceProvider;
            pwb pwbVar = new pwb(parentActivity, so5Var, M0, j, stbVar8);
            pwbVar.G = true;
            pwbVar.setImportantForAccessibility(4);
            pwbVar.x = yi1Var;
            Drawable drawable = yi1Var.I;
            i5 = ((e) yi1Var).currentAccount;
            Drawable e = tr8.e(drawable, i5, yi1Var.G, yi1Var.K);
            yi1Var.I = e;
            pwbVar.setOverrideBackground(e);
            wi1Var = pwbVar;
        } else if (i == 2) {
            Activity parentActivity2 = yi1Var.getParentActivity();
            i4 = ((e) yi1Var).currentAccount;
            stbVar7 = ((e) yi1Var).resourceProvider;
            wi1 wi1Var2 = new wi1(i4, stbVar7, parentActivity2);
            wi1Var2.setWithRemovedStub(true);
            String h = rg2.h(yi1Var.G);
            if (h == null && yi1Var.G == null && yi1Var.H != null) {
                h = "❌";
            }
            wi1Var2.a(h, false);
            wi1Var2.setGalleryWallpaper(yi1Var.H);
            wi1Var2.setOnEmoticonSelected(new qic(this) {
                public final li1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    li1 li1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            yi1 yi1Var2 = li1Var.c;
                            if (str == null) {
                                yi1Var2.G = yi1Var2.H;
                            } else if (str.equals("❌")) {
                                yi1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                yi1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                yi1Var2.G.settings.emoticon = str;
                            }
                            yi1Var2.e1(true);
                            yi1Var2.h1(true);
                            return;
                        default:
                            yi1 yi1Var3 = li1Var.c;
                            yi1Var3.s = ((Integer) obj).intValue();
                            if (yi1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                yi1Var3.E = null;
                            }
                            yi1Var3.e1(true);
                            yi1Var3.i1();
                            yi1Var3.g1(true);
                            return;
                    }
                }
            });
            wi1Var = wi1Var2;
        } else if (i == 5) {
            wi1Var = new qqb(yi1Var.getParentActivity(), yi1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = yi1Var.getParentActivity();
            stbVar6 = ((e) yi1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = stbVar6;
            ura uraVar = new ura(parentActivity3);
            frameLayout.a = uraVar;
            uraVar.setTextSize(16);
            uub.W(uraVar, wtb.G6, stbVar6);
            frameLayout.addView(uraVar, sye.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new cm(pl.M(24.0f), 13, frameLayout, false);
            wi1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = yi1Var.getParentActivity();
            i3 = ((e) yi1Var).currentAccount;
            stbVar5 = ((e) yi1Var).resourceProvider;
            pi1 pi1Var = new pi1(i3, stbVar5, parentActivity4);
            pi1Var.b.setOnItemClickListener(new l0(this, pi1Var, (byte) 6));
            wi1Var = pi1Var;
        } else if (i == 4) {
            Activity parentActivity5 = yi1Var.getParentActivity();
            i2 = ((e) yi1Var).currentAccount;
            stbVar4 = ((e) yi1Var).resourceProvider;
            d98 d98Var = new d98(0, i2, stbVar4, parentActivity5);
            d98Var.setDivider(false);
            d98Var.setOnColorClick(new qic(this) {
                public final li1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    li1 li1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            yi1 yi1Var2 = li1Var.c;
                            if (str == null) {
                                yi1Var2.G = yi1Var2.H;
                            } else if (str.equals("❌")) {
                                yi1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                yi1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                yi1Var2.G.settings.emoticon = str;
                            }
                            yi1Var2.e1(true);
                            yi1Var2.h1(true);
                            return;
                        default:
                            yi1 yi1Var3 = li1Var.c;
                            yi1Var3.s = ((Integer) obj).intValue();
                            if (yi1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                yi1Var3.E = null;
                            }
                            yi1Var3.e1(true);
                            yi1Var3.i1();
                            yi1Var3.g1(true);
                            return;
                    }
                }
            });
            wi1Var = d98Var;
        } else if (i == 1) {
            FrameLayout ri1Var = new ri1(yi1Var, yi1Var.getParentActivity());
            wi1Var = ri1Var;
            if (yi1Var.d) {
                ri1Var.setTag(-33024);
                wi1Var = ri1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = yi1Var.getParentActivity();
            stbVar3 = ((e) yi1Var).resourceProvider;
            wi1Var = new hj5(parentActivity6, stbVar3);
        } else if (i == 9) {
            Activity parentActivity7 = yi1Var.getParentActivity();
            stbVar2 = ((e) yi1Var).resourceProvider;
            wi1Var = new n88(stbVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = yi1Var.getParentActivity();
            stbVar = ((e) yi1Var).resourceProvider;
            mn4 mn4Var = new mn4(parentActivity8, stbVar);
            mn4Var.setIsSingleCell(true);
            mn4Var.setViewType(35);
            wi1Var = mn4Var;
        } else {
            wi1Var = new grb(yi1Var.getParentActivity());
        }
        return new pd9(wi1Var);
    }

    @Override
    public final void y(pd9 pd9Var) {
        View view = pd9Var.a;
        boolean z = view instanceof ri1;
        yi1 yi1Var = this.c;
        if (z) {
            qi1 qi1Var = ((ri1) view).b;
            TLRPC.EmojiStatus emojiStatus = yi1Var.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                qi1Var.c(qg7.a(emojiStatus), false);
                qi1Var.d(((TLRPC.TL_emojiStatusCollectible) yi1Var.E).pattern_document_id, true, false);
            } else {
                qi1Var.b(yi1Var.s, false);
                qi1Var.d(yi1Var.x, false, false);
            }
            qi1Var.e(vh3.f(yi1Var.E), vh3.A(yi1Var.E), false);
            qi1Var.setForum(yi1Var.V0());
            qi1Var.a(yi1Var.f);
        } else if (view instanceof pwb) {
            ((pwb) view).setOverrideBackground(yi1Var.I);
        } else {
            yi1.f1(view);
        }
    }
}
