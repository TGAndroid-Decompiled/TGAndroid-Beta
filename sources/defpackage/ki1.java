package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ki1 extends sd9 {
    public final xi1 c;

    public ki1(xi1 xi1Var) {
        this.c = xi1Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        xi1 xi1Var = this.c;
        if (i == xi1Var.T) {
            return 0;
        }
        if (i == xi1Var.X) {
            return 2;
        }
        if (i == xi1Var.a0) {
            return 1;
        }
        if (i == xi1Var.U) {
            return 3;
        }
        if (i == xi1Var.c0) {
            return 4;
        }
        if (i != xi1Var.V && i != xi1Var.d0 && i != xi1Var.g0 && i != xi1Var.i0 && i != xi1Var.k0) {
            if (i != xi1Var.Y && i != xi1Var.f0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        xi1 xi1Var = this.c;
        long j = xi1Var.a;
        int i7 = ue9Var.f;
        View view = ue9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                tsb tsbVar = (tsb) view;
                                tsbVar.setFixedSize(0);
                                if (i == xi1Var.b0) {
                                    tsbVar.setFixedSize(12);
                                    tsbVar.setText("");
                                    return;
                                } else if (i == xi1Var.W) {
                                    tsbVar.setText(ag6.M0(2131752268, null));
                                    return;
                                } else if (i == xi1Var.Z) {
                                    tsbVar.setText(ag6.M0(xi1Var.R0(), null));
                                    return;
                                } else if (i == xi1Var.e0) {
                                    tsbVar.setText(ag6.M0(xi1Var.O0(), null));
                                    return;
                                } else if (i == xi1Var.h0) {
                                    tsbVar.setText(ag6.M0(xi1Var.I0(), null));
                                    return;
                                } else if (i == xi1Var.j0) {
                                    tsbVar.setText(ag6.M0(xi1Var.E0(), null));
                                    return;
                                } else if (i == xi1Var.l0) {
                                    tsbVar.setText(ag6.M0(xi1Var.P0(), null));
                                    return;
                                } else if (i == 0) {
                                    tsbVar.setText("");
                                    tsbVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        li1 li1Var = (li1) view;
                        li1Var.e = false;
                        gta gtaVar = li1Var.a;
                        li1Var.setWillNotDraw(true);
                        if (i == xi1Var.V) {
                            i6 = ((e) xi1Var).currentAccount;
                            li1Var.a(i6, xi1Var.f, true);
                            gtaVar.l(ag6.M0(2131752267, null), false);
                            if (xi1Var.b < xi1Var.getMessagesController().n4.g2.f()) {
                                li1Var.e(xi1Var.getMessagesController().n4.g2.f());
                            } else {
                                li1Var.e(0);
                            }
                            li1Var.c(xi1Var.n, false, false);
                            return;
                        } else if (i == xi1Var.d0) {
                            i5 = ((e) xi1Var).currentAccount;
                            li1Var.a(i5, xi1Var.s, false);
                            gtaVar.l(ag6.M0(2131752281, null), false);
                            if (xi1Var.f0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            li1Var.e = z;
                            li1Var.setWillNotDraw(!z);
                            if (xi1Var.b < xi1Var.N0()) {
                                li1Var.e(xi1Var.N0());
                            } else {
                                li1Var.e(0);
                            }
                            li1Var.c(xi1Var.x, false, false);
                            return;
                        } else if (i == xi1Var.g0) {
                            i4 = ((e) xi1Var).currentAccount;
                            li1Var.a(i4, xi1Var.s, false);
                            gtaVar.l(ag6.M0(xi1Var.K0(), null), false);
                            if (xi1Var.b < xi1Var.J0()) {
                                li1Var.e(xi1Var.J0());
                            } else {
                                li1Var.e(0);
                            }
                            li1Var.c(uh3.f(xi1Var.E), uh3.A(xi1Var.E), false);
                            return;
                        } else if (i == xi1Var.i0) {
                            i3 = ((e) xi1Var).currentAccount;
                            li1Var.a(i3, xi1Var.s, false);
                            gtaVar.l(ag6.M0(xi1Var.F0(), null), false);
                            if (xi1Var.b < xi1Var.L0()) {
                                li1Var.e(xi1Var.L0());
                            } else {
                                li1Var.e(0);
                            }
                            TLRPC.ChatFull N0 = xi1Var.getMessagesController().N0(-j);
                            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                                li1Var.c(xi1Var.H0(stickerSet2), false, false);
                                return;
                            } else {
                                li1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == xi1Var.k0) {
                            gtaVar.l(ag6.M0(xi1Var.Q0(), null), false);
                            li1Var.e(0);
                            TLRPC.ChatFull N02 = xi1Var.getMessagesController().N0(-j);
                            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                                li1Var.d(xi1Var.G0(stickerSet));
                                return;
                            } else {
                                li1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    dsb dsbVar = (dsb) view;
                    if (i == xi1Var.f0) {
                        dsbVar.k(ag6.M0(2131752286, null), false);
                        return;
                    }
                    dsbVar.k(ag6.M0(xi1Var.T0(), null), false);
                    if (xi1Var.b < xi1Var.D0()) {
                        dsbVar.j(xi1Var.D0());
                        return;
                    } else {
                        dsbVar.j(0);
                        return;
                    }
                }
                ((la8) view).a(xi1Var.s, false);
                return;
            }
            ((oi1) view).a(xi1Var.f, false);
            return;
        }
        qi1 qi1Var = (qi1) view;
        t98 t98Var = qi1Var.a;
        pi1 pi1Var = qi1Var.b;
        i2 = ((e) xi1Var).currentAccount;
        t98Var.b(i2, xi1Var.s, false);
        pi1Var.b(xi1Var.s, false);
        pi1Var.d(xi1Var.x, false, false);
        pi1Var.setForum(xi1Var.V0());
        pi1Var.e(uh3.f(xi1Var.E), false, false);
        pi1Var.a(xi1Var.f);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        hvb hvbVar;
        hvb hvbVar2;
        hvb hvbVar3;
        int i2;
        hvb hvbVar4;
        int i3;
        hvb hvbVar5;
        vi1 vi1Var;
        hvb hvbVar6;
        int i4;
        hvb hvbVar7;
        zo5 zo5Var;
        hvb hvbVar8;
        int i5;
        xi1 xi1Var = this.c;
        if (i == 0) {
            Activity parentActivity = xi1Var.getParentActivity();
            zo5Var = ((e) xi1Var).parentLayout;
            int M0 = xi1Var.M0();
            long j = xi1Var.a;
            hvbVar8 = ((e) xi1Var).resourceProvider;
            fyb fybVar = new fyb(parentActivity, zo5Var, M0, j, hvbVar8);
            fybVar.G = true;
            fybVar.setImportantForAccessibility(4);
            fybVar.x = xi1Var;
            Drawable drawable = xi1Var.I;
            i5 = ((e) xi1Var).currentAccount;
            Drawable e = dt8.e(drawable, i5, xi1Var.G, xi1Var.K);
            xi1Var.I = e;
            fybVar.setOverrideBackground(e);
            vi1Var = fybVar;
        } else if (i == 2) {
            Activity parentActivity2 = xi1Var.getParentActivity();
            i4 = ((e) xi1Var).currentAccount;
            hvbVar7 = ((e) xi1Var).resourceProvider;
            vi1 vi1Var2 = new vi1(i4, hvbVar7, parentActivity2);
            vi1Var2.setWithRemovedStub(true);
            String h = qg2.h(xi1Var.G);
            if (h == null && xi1Var.G == null && xi1Var.H != null) {
                h = "❌";
            }
            vi1Var2.a(h, false);
            vi1Var2.setGalleryWallpaper(xi1Var.H);
            vi1Var2.setOnEmoticonSelected(new fkc(this) {
                public final ki1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    ki1 ki1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            xi1 xi1Var2 = ki1Var.c;
                            if (str == null) {
                                xi1Var2.G = xi1Var2.H;
                            } else if (str.equals("❌")) {
                                xi1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                xi1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                xi1Var2.G.settings.emoticon = str;
                            }
                            xi1Var2.e1(true);
                            xi1Var2.h1(true);
                            return;
                        default:
                            xi1 xi1Var3 = ki1Var.c;
                            xi1Var3.s = ((Integer) obj).intValue();
                            if (xi1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                xi1Var3.E = null;
                            }
                            xi1Var3.e1(true);
                            xi1Var3.i1();
                            xi1Var3.g1(true);
                            return;
                    }
                }
            });
            vi1Var = vi1Var2;
        } else if (i == 5) {
            vi1Var = new dsb(xi1Var.getParentActivity(), xi1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = xi1Var.getParentActivity();
            hvbVar6 = ((e) xi1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = hvbVar6;
            gta gtaVar = new gta(parentActivity3);
            frameLayout.a = gtaVar;
            gtaVar.setTextSize(16);
            jwb.W(gtaVar, lvb.G6, hvbVar6);
            frameLayout.addView(gtaVar, j0f.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new cm(pl.M(24.0f), 13, frameLayout, false);
            vi1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = xi1Var.getParentActivity();
            i3 = ((e) xi1Var).currentAccount;
            hvbVar5 = ((e) xi1Var).resourceProvider;
            oi1 oi1Var = new oi1(i3, hvbVar5, parentActivity4);
            oi1Var.b.setOnItemClickListener(new l0(this, oi1Var, (byte) 6));
            vi1Var = oi1Var;
        } else if (i == 4) {
            Activity parentActivity5 = xi1Var.getParentActivity();
            i2 = ((e) xi1Var).currentAccount;
            hvbVar4 = ((e) xi1Var).resourceProvider;
            la8 la8Var = new la8(0, i2, hvbVar4, parentActivity5);
            la8Var.setDivider(false);
            la8Var.setOnColorClick(new fkc(this) {
                public final ki1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    ki1 ki1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            xi1 xi1Var2 = ki1Var.c;
                            if (str == null) {
                                xi1Var2.G = xi1Var2.H;
                            } else if (str.equals("❌")) {
                                xi1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                xi1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                xi1Var2.G.settings.emoticon = str;
                            }
                            xi1Var2.e1(true);
                            xi1Var2.h1(true);
                            return;
                        default:
                            xi1 xi1Var3 = ki1Var.c;
                            xi1Var3.s = ((Integer) obj).intValue();
                            if (xi1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                xi1Var3.E = null;
                            }
                            xi1Var3.e1(true);
                            xi1Var3.i1();
                            xi1Var3.g1(true);
                            return;
                    }
                }
            });
            vi1Var = la8Var;
        } else if (i == 1) {
            FrameLayout qi1Var = new qi1(xi1Var, xi1Var.getParentActivity());
            vi1Var = qi1Var;
            if (xi1Var.d) {
                qi1Var.setTag(-33024);
                vi1Var = qi1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = xi1Var.getParentActivity();
            hvbVar3 = ((e) xi1Var).resourceProvider;
            vi1Var = new pj5(parentActivity6, hvbVar3);
        } else if (i == 9) {
            Activity parentActivity7 = xi1Var.getParentActivity();
            hvbVar2 = ((e) xi1Var).resourceProvider;
            vi1Var = new v98(hvbVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = xi1Var.getParentActivity();
            hvbVar = ((e) xi1Var).resourceProvider;
            vn4 vn4Var = new vn4(parentActivity8, hvbVar);
            vn4Var.setIsSingleCell(true);
            vn4Var.setViewType(35);
            vi1Var = vn4Var;
        } else {
            vi1Var = new tsb(xi1Var.getParentActivity());
        }
        return new ue9(vi1Var);
    }

    @Override
    public final void y(ue9 ue9Var) {
        View view = ue9Var.a;
        boolean z = view instanceof qi1;
        xi1 xi1Var = this.c;
        if (z) {
            pi1 pi1Var = ((qi1) view).b;
            TLRPC.EmojiStatus emojiStatus = xi1Var.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                pi1Var.c(ah7.a(emojiStatus), false);
                pi1Var.d(((TLRPC.TL_emojiStatusCollectible) xi1Var.E).pattern_document_id, true, false);
            } else {
                pi1Var.b(xi1Var.s, false);
                pi1Var.d(xi1Var.x, false, false);
            }
            pi1Var.e(uh3.f(xi1Var.E), uh3.A(xi1Var.E), false);
            pi1Var.setForum(xi1Var.V0());
            pi1Var.a(xi1Var.f);
        } else if (view instanceof fyb) {
            ((fyb) view).setOverrideBackground(xi1Var.I);
        } else {
            xi1.f1(view);
        }
    }
}
