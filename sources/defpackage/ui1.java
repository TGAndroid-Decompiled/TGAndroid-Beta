package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ui1 extends gf9 {
    public final hj1 c;

    public ui1(hj1 hj1Var) {
        this.c = hj1Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
        hj1 hj1Var = this.c;
        if (i == hj1Var.T) {
            return 0;
        }
        if (i == hj1Var.X) {
            return 2;
        }
        if (i == hj1Var.a0) {
            return 1;
        }
        if (i == hj1Var.U) {
            return 3;
        }
        if (i == hj1Var.c0) {
            return 4;
        }
        if (i != hj1Var.V && i != hj1Var.d0 && i != hj1Var.g0 && i != hj1Var.i0 && i != hj1Var.k0) {
            if (i != hj1Var.Y && i != hj1Var.f0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        hj1 hj1Var = this.c;
        long j = hj1Var.a;
        int i7 = ig9Var.f;
        View view = ig9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                wtb wtbVar = (wtb) view;
                                wtbVar.setFixedSize(0);
                                if (i == hj1Var.b0) {
                                    wtbVar.setFixedSize(12);
                                    wtbVar.setText("");
                                    return;
                                } else if (i == hj1Var.W) {
                                    wtbVar.setText(kh6.M0(2131752269, null));
                                    return;
                                } else if (i == hj1Var.Z) {
                                    wtbVar.setText(kh6.M0(hj1Var.R0(), null));
                                    return;
                                } else if (i == hj1Var.e0) {
                                    wtbVar.setText(kh6.M0(hj1Var.O0(), null));
                                    return;
                                } else if (i == hj1Var.h0) {
                                    wtbVar.setText(kh6.M0(hj1Var.I0(), null));
                                    return;
                                } else if (i == hj1Var.j0) {
                                    wtbVar.setText(kh6.M0(hj1Var.E0(), null));
                                    return;
                                } else if (i == hj1Var.l0) {
                                    wtbVar.setText(kh6.M0(hj1Var.P0(), null));
                                    return;
                                } else if (i == 0) {
                                    wtbVar.setText("");
                                    wtbVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        vi1 vi1Var = (vi1) view;
                        vi1Var.e = false;
                        qua quaVar = vi1Var.a;
                        vi1Var.setWillNotDraw(true);
                        if (i == hj1Var.V) {
                            i6 = ((e) hj1Var).currentAccount;
                            vi1Var.a(i6, hj1Var.f, true);
                            quaVar.l(kh6.M0(2131752268, null), false);
                            if (hj1Var.b < hj1Var.getMessagesController().n4.g2.f()) {
                                vi1Var.e(hj1Var.getMessagesController().n4.g2.f());
                            } else {
                                vi1Var.e(0);
                            }
                            vi1Var.c(hj1Var.n, false, false);
                            return;
                        } else if (i == hj1Var.d0) {
                            i5 = ((e) hj1Var).currentAccount;
                            vi1Var.a(i5, hj1Var.s, false);
                            quaVar.l(kh6.M0(2131752282, null), false);
                            if (hj1Var.f0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            vi1Var.e = z;
                            vi1Var.setWillNotDraw(!z);
                            if (hj1Var.b < hj1Var.N0()) {
                                vi1Var.e(hj1Var.N0());
                            } else {
                                vi1Var.e(0);
                            }
                            vi1Var.c(hj1Var.x, false, false);
                            return;
                        } else if (i == hj1Var.g0) {
                            i4 = ((e) hj1Var).currentAccount;
                            vi1Var.a(i4, hj1Var.s, false);
                            quaVar.l(kh6.M0(hj1Var.K0(), null), false);
                            if (hj1Var.b < hj1Var.J0()) {
                                vi1Var.e(hj1Var.J0());
                            } else {
                                vi1Var.e(0);
                            }
                            vi1Var.c(gi3.f(hj1Var.E), gi3.A(hj1Var.E), false);
                            return;
                        } else if (i == hj1Var.i0) {
                            i3 = ((e) hj1Var).currentAccount;
                            vi1Var.a(i3, hj1Var.s, false);
                            quaVar.l(kh6.M0(hj1Var.F0(), null), false);
                            if (hj1Var.b < hj1Var.L0()) {
                                vi1Var.e(hj1Var.L0());
                            } else {
                                vi1Var.e(0);
                            }
                            TLRPC.ChatFull N0 = hj1Var.getMessagesController().N0(-j);
                            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                                vi1Var.c(hj1Var.H0(stickerSet2), false, false);
                                return;
                            } else {
                                vi1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == hj1Var.k0) {
                            quaVar.l(kh6.M0(hj1Var.Q0(), null), false);
                            vi1Var.e(0);
                            TLRPC.ChatFull N02 = hj1Var.getMessagesController().N0(-j);
                            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                                vi1Var.d(hj1Var.G0(stickerSet));
                                return;
                            } else {
                                vi1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    gtb gtbVar = (gtb) view;
                    if (i == hj1Var.f0) {
                        gtbVar.k(kh6.M0(2131752287, null), false);
                        return;
                    }
                    gtbVar.k(kh6.M0(hj1Var.T0(), null), false);
                    if (hj1Var.b < hj1Var.D0()) {
                        gtbVar.j(hj1Var.D0());
                        return;
                    } else {
                        gtbVar.j(0);
                        return;
                    }
                }
                ((xb8) view).a(hj1Var.s, false);
                return;
            }
            ((yi1) view).a(hj1Var.f, false);
            return;
        }
        aj1 aj1Var = (aj1) view;
        fb8 fb8Var = aj1Var.a;
        zi1 zi1Var = aj1Var.b;
        i2 = ((e) hj1Var).currentAccount;
        fb8Var.b(i2, hj1Var.s, false);
        zi1Var.b(hj1Var.s, false);
        zi1Var.d(hj1Var.x, false, false);
        zi1Var.setForum(hj1Var.V0());
        zi1Var.e(gi3.f(hj1Var.E), false, false);
        zi1Var.a(hj1Var.f);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3;
        int i2;
        iwb iwbVar4;
        int i3;
        iwb iwbVar5;
        fj1 fj1Var;
        iwb iwbVar6;
        int i4;
        iwb iwbVar7;
        jq5 jq5Var;
        iwb iwbVar8;
        int i5;
        hj1 hj1Var = this.c;
        if (i == 0) {
            Activity parentActivity = hj1Var.getParentActivity();
            jq5Var = ((e) hj1Var).parentLayout;
            int M0 = hj1Var.M0();
            long j = hj1Var.a;
            iwbVar8 = ((e) hj1Var).resourceProvider;
            gzb gzbVar = new gzb(parentActivity, jq5Var, M0, j, iwbVar8);
            gzbVar.G = true;
            gzbVar.setImportantForAccessibility(4);
            gzbVar.x = hj1Var;
            Drawable drawable = hj1Var.I;
            i5 = ((e) hj1Var).currentAccount;
            Drawable e = pu8.e(drawable, i5, hj1Var.G, hj1Var.K);
            hj1Var.I = e;
            gzbVar.setOverrideBackground(e);
            fj1Var = gzbVar;
        } else if (i == 2) {
            Activity parentActivity2 = hj1Var.getParentActivity();
            i4 = ((e) hj1Var).currentAccount;
            iwbVar7 = ((e) hj1Var).resourceProvider;
            fj1 fj1Var2 = new fj1(i4, iwbVar7, parentActivity2);
            fj1Var2.setWithRemovedStub(true);
            String h = zg2.h(hj1Var.G);
            if (h == null && hj1Var.G == null && hj1Var.H != null) {
                h = "❌";
            }
            fj1Var2.a(h, false);
            fj1Var2.setGalleryWallpaper(hj1Var.H);
            fj1Var2.setOnEmoticonSelected(new glc(this) {
                public final ui1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    ui1 ui1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            hj1 hj1Var2 = ui1Var.c;
                            if (str == null) {
                                hj1Var2.G = hj1Var2.H;
                            } else if (str.equals("❌")) {
                                hj1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                hj1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                hj1Var2.G.settings.emoticon = str;
                            }
                            hj1Var2.e1(true);
                            hj1Var2.h1(true);
                            return;
                        default:
                            hj1 hj1Var3 = ui1Var.c;
                            hj1Var3.s = ((Integer) obj).intValue();
                            if (hj1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                hj1Var3.E = null;
                            }
                            hj1Var3.e1(true);
                            hj1Var3.i1();
                            hj1Var3.g1(true);
                            return;
                    }
                }
            });
            fj1Var = fj1Var2;
        } else if (i == 5) {
            fj1Var = new gtb(hj1Var.getParentActivity(), hj1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = hj1Var.getParentActivity();
            iwbVar6 = ((e) hj1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = iwbVar6;
            qua quaVar = new qua(parentActivity3);
            frameLayout.a = quaVar;
            quaVar.setTextSize(16);
            lxb.W(quaVar, nwb.G6, iwbVar6);
            frameLayout.addView(quaVar, k1f.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new om(bm.M(24.0f), 13, frameLayout, false);
            fj1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = hj1Var.getParentActivity();
            i3 = ((e) hj1Var).currentAccount;
            iwbVar5 = ((e) hj1Var).resourceProvider;
            yi1 yi1Var = new yi1(i3, iwbVar5, parentActivity4);
            yi1Var.b.setOnItemClickListener(new l0(this, yi1Var, (byte) 6));
            fj1Var = yi1Var;
        } else if (i == 4) {
            Activity parentActivity5 = hj1Var.getParentActivity();
            i2 = ((e) hj1Var).currentAccount;
            iwbVar4 = ((e) hj1Var).resourceProvider;
            xb8 xb8Var = new xb8(0, i2, iwbVar4, parentActivity5);
            xb8Var.setDivider(false);
            xb8Var.setOnColorClick(new glc(this) {
                public final ui1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    ui1 ui1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            hj1 hj1Var2 = ui1Var.c;
                            if (str == null) {
                                hj1Var2.G = hj1Var2.H;
                            } else if (str.equals("❌")) {
                                hj1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                hj1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                hj1Var2.G.settings.emoticon = str;
                            }
                            hj1Var2.e1(true);
                            hj1Var2.h1(true);
                            return;
                        default:
                            hj1 hj1Var3 = ui1Var.c;
                            hj1Var3.s = ((Integer) obj).intValue();
                            if (hj1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                hj1Var3.E = null;
                            }
                            hj1Var3.e1(true);
                            hj1Var3.i1();
                            hj1Var3.g1(true);
                            return;
                    }
                }
            });
            fj1Var = xb8Var;
        } else if (i == 1) {
            FrameLayout aj1Var = new aj1(hj1Var, hj1Var.getParentActivity());
            fj1Var = aj1Var;
            if (hj1Var.d) {
                aj1Var.setTag(-33024);
                fj1Var = aj1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = hj1Var.getParentActivity();
            iwbVar3 = ((e) hj1Var).resourceProvider;
            fj1Var = new zk5(parentActivity6, iwbVar3);
        } else if (i == 9) {
            Activity parentActivity7 = hj1Var.getParentActivity();
            iwbVar2 = ((e) hj1Var).resourceProvider;
            fj1Var = new hb8(iwbVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = hj1Var.getParentActivity();
            iwbVar = ((e) hj1Var).resourceProvider;
            bo4 bo4Var = new bo4(parentActivity8, iwbVar);
            bo4Var.setIsSingleCell(true);
            bo4Var.setViewType(35);
            fj1Var = bo4Var;
        } else {
            fj1Var = new wtb(hj1Var.getParentActivity());
        }
        return new ig9(fj1Var);
    }

    @Override
    public final void y(ig9 ig9Var) {
        View view = ig9Var.a;
        boolean z = view instanceof aj1;
        hj1 hj1Var = this.c;
        if (z) {
            zi1 zi1Var = ((aj1) view).b;
            TLRPC.EmojiStatus emojiStatus = hj1Var.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                zi1Var.c(ni7.a(emojiStatus), false);
                zi1Var.d(((TLRPC.TL_emojiStatusCollectible) hj1Var.E).pattern_document_id, true, false);
            } else {
                zi1Var.b(hj1Var.s, false);
                zi1Var.d(hj1Var.x, false, false);
            }
            zi1Var.e(gi3.f(hj1Var.E), gi3.A(hj1Var.E), false);
            zi1Var.setForum(hj1Var.V0());
            zi1Var.a(hj1Var.f);
        } else if (view instanceof gzb) {
            ((gzb) view).setOverrideBackground(hj1Var.I);
        } else {
            hj1.f1(view);
        }
    }
}
