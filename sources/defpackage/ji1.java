package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ji1 extends t99 {
    public final wi1 c;

    public ji1(wi1 wi1Var) {
        this.c = wi1Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        wi1 wi1Var = this.c;
        if (i == wi1Var.T) {
            return 0;
        }
        if (i == wi1Var.X) {
            return 2;
        }
        if (i == wi1Var.a0) {
            return 1;
        }
        if (i == wi1Var.U) {
            return 3;
        }
        if (i == wi1Var.c0) {
            return 4;
        }
        if (i != wi1Var.V && i != wi1Var.d0 && i != wi1Var.g0 && i != wi1Var.i0 && i != wi1Var.k0) {
            if (i != wi1Var.Y && i != wi1Var.f0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        wi1 wi1Var = this.c;
        long j = wi1Var.a;
        int i7 = xa9Var.f;
        View view = xa9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                job jobVar = (job) view;
                                jobVar.setFixedSize(0);
                                if (i == wi1Var.b0) {
                                    jobVar.setFixedSize(12);
                                    jobVar.setText("");
                                    return;
                                } else if (i == wi1Var.W) {
                                    jobVar.setText(nd6.M0(2131752244, null));
                                    return;
                                } else if (i == wi1Var.Z) {
                                    jobVar.setText(nd6.M0(wi1Var.R0(), null));
                                    return;
                                } else if (i == wi1Var.e0) {
                                    jobVar.setText(nd6.M0(wi1Var.O0(), null));
                                    return;
                                } else if (i == wi1Var.h0) {
                                    jobVar.setText(nd6.M0(wi1Var.I0(), null));
                                    return;
                                } else if (i == wi1Var.j0) {
                                    jobVar.setText(nd6.M0(wi1Var.E0(), null));
                                    return;
                                } else if (i == wi1Var.l0) {
                                    jobVar.setText(nd6.M0(wi1Var.P0(), null));
                                    return;
                                } else if (i == 0) {
                                    jobVar.setText("");
                                    jobVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        ki1 ki1Var = (ki1) view;
                        ki1Var.e = false;
                        yoa yoaVar = ki1Var.a;
                        ki1Var.setWillNotDraw(true);
                        if (i == wi1Var.V) {
                            i6 = ((e) wi1Var).currentAccount;
                            ki1Var.a(i6, wi1Var.f, true);
                            yoaVar.l(nd6.M0(2131752243, null), false);
                            if (wi1Var.b < wi1Var.getMessagesController().m4.d2.f()) {
                                ki1Var.e(wi1Var.getMessagesController().m4.d2.f());
                            } else {
                                ki1Var.e(0);
                            }
                            ki1Var.c(wi1Var.n, false, false);
                            return;
                        } else if (i == wi1Var.d0) {
                            i5 = ((e) wi1Var).currentAccount;
                            ki1Var.a(i5, wi1Var.s, false);
                            yoaVar.l(nd6.M0(2131752257, null), false);
                            if (wi1Var.f0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ki1Var.e = z;
                            ki1Var.setWillNotDraw(!z);
                            if (wi1Var.b < wi1Var.N0()) {
                                ki1Var.e(wi1Var.N0());
                            } else {
                                ki1Var.e(0);
                            }
                            ki1Var.c(wi1Var.x, false, false);
                            return;
                        } else if (i == wi1Var.g0) {
                            i4 = ((e) wi1Var).currentAccount;
                            ki1Var.a(i4, wi1Var.s, false);
                            yoaVar.l(nd6.M0(wi1Var.K0(), null), false);
                            if (wi1Var.b < wi1Var.J0()) {
                                ki1Var.e(wi1Var.J0());
                            } else {
                                ki1Var.e(0);
                            }
                            ki1Var.c(fh3.f(wi1Var.E), fh3.A(wi1Var.E), false);
                            return;
                        } else if (i == wi1Var.i0) {
                            i3 = ((e) wi1Var).currentAccount;
                            ki1Var.a(i3, wi1Var.s, false);
                            yoaVar.l(nd6.M0(wi1Var.F0(), null), false);
                            if (wi1Var.b < wi1Var.L0()) {
                                ki1Var.e(wi1Var.L0());
                            } else {
                                ki1Var.e(0);
                            }
                            TLRPC.ChatFull O0 = wi1Var.getMessagesController().O0(-j);
                            if (O0 != null && (stickerSet2 = O0.emojiset) != null) {
                                ki1Var.c(wi1Var.H0(stickerSet2), false, false);
                                return;
                            } else {
                                ki1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == wi1Var.k0) {
                            yoaVar.l(nd6.M0(wi1Var.Q0(), null), false);
                            ki1Var.e(0);
                            TLRPC.ChatFull O02 = wi1Var.getMessagesController().O0(-j);
                            if (O02 != null && (stickerSet = O02.stickerset) != null) {
                                ki1Var.d(wi1Var.G0(stickerSet));
                                return;
                            } else {
                                ki1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    tnb tnbVar = (tnb) view;
                    if (i == wi1Var.f0) {
                        tnbVar.k(nd6.M0(2131752262, null), false);
                        return;
                    }
                    tnbVar.k(nd6.M0(wi1Var.T0(), null), false);
                    if (wi1Var.b < wi1Var.D0()) {
                        tnbVar.j(wi1Var.D0());
                        return;
                    } else {
                        tnbVar.j(0);
                        return;
                    }
                }
                ((l68) view).a(wi1Var.s, false);
                return;
            }
            ((ni1) view).a(wi1Var.f, false);
            return;
        }
        pi1 pi1Var = (pi1) view;
        t58 t58Var = pi1Var.a;
        oi1 oi1Var = pi1Var.b;
        i2 = ((e) wi1Var).currentAccount;
        t58Var.b(i2, wi1Var.s, false);
        oi1Var.b(wi1Var.s, false);
        oi1Var.d(wi1Var.x, false, false);
        oi1Var.setForum(wi1Var.V0());
        oi1Var.e(fh3.f(wi1Var.E), false, false);
        oi1Var.a(wi1Var.f);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        wqb wqbVar;
        wqb wqbVar2;
        wqb wqbVar3;
        int i2;
        wqb wqbVar4;
        int i3;
        wqb wqbVar5;
        ui1 ui1Var;
        wqb wqbVar6;
        int i4;
        wqb wqbVar7;
        qm5 qm5Var;
        wqb wqbVar8;
        int i5;
        wi1 wi1Var = this.c;
        if (i == 0) {
            Activity parentActivity = wi1Var.getParentActivity();
            qm5Var = ((e) wi1Var).parentLayout;
            int M0 = wi1Var.M0();
            long j = wi1Var.a;
            wqbVar8 = ((e) wi1Var).resourceProvider;
            vtb vtbVar = new vtb(parentActivity, qm5Var, M0, j, wqbVar8);
            vtbVar.G = true;
            vtbVar.setImportantForAccessibility(4);
            vtbVar.x = wi1Var;
            Drawable drawable = wi1Var.I;
            i5 = ((e) wi1Var).currentAccount;
            Drawable e = ap8.e(drawable, i5, wi1Var.G, wi1Var.K);
            wi1Var.I = e;
            vtbVar.setOverrideBackground(e);
            ui1Var = vtbVar;
        } else if (i == 2) {
            Activity parentActivity2 = wi1Var.getParentActivity();
            i4 = ((e) wi1Var).currentAccount;
            wqbVar7 = ((e) wi1Var).resourceProvider;
            ui1 ui1Var2 = new ui1(i4, wqbVar7, parentActivity2);
            ui1Var2.setWithRemovedStub(true);
            String h = gg2.h(wi1Var.G);
            if (h == null && wi1Var.G == null && wi1Var.H != null) {
                h = "❌";
            }
            ui1Var2.a(h, false);
            ui1Var2.setGalleryWallpaper(wi1Var.H);
            ui1Var2.setOnEmoticonSelected(new rfc(this) {
                public final ji1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    ji1 ji1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            wi1 wi1Var2 = ji1Var.c;
                            if (str == null) {
                                wi1Var2.G = wi1Var2.H;
                            } else if (str.equals("❌")) {
                                wi1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                wi1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                wi1Var2.G.settings.emoticon = str;
                            }
                            wi1Var2.e1(true);
                            wi1Var2.h1(true);
                            return;
                        default:
                            wi1 wi1Var3 = ji1Var.c;
                            wi1Var3.s = ((Integer) obj).intValue();
                            if (wi1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                wi1Var3.E = null;
                            }
                            wi1Var3.e1(true);
                            wi1Var3.i1();
                            wi1Var3.g1(true);
                            return;
                    }
                }
            });
            ui1Var = ui1Var2;
        } else if (i == 5) {
            ui1Var = new tnb(wi1Var.getParentActivity(), wi1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = wi1Var.getParentActivity();
            wqbVar6 = ((e) wi1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = wqbVar6;
            yoa yoaVar = new yoa(parentActivity3);
            frameLayout.a = yoaVar;
            yoaVar.setTextSize(16);
            asb.W(yoaVar, brb.G6, wqbVar6);
            frameLayout.addView(yoaVar, dve.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new um(hm.L(24.0f), 13, frameLayout, false);
            ui1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = wi1Var.getParentActivity();
            i3 = ((e) wi1Var).currentAccount;
            wqbVar5 = ((e) wi1Var).resourceProvider;
            ni1 ni1Var = new ni1(i3, wqbVar5, parentActivity4);
            ni1Var.b.setOnItemClickListener(new l0(this, ni1Var, (byte) 6));
            ui1Var = ni1Var;
        } else if (i == 4) {
            Activity parentActivity5 = wi1Var.getParentActivity();
            i2 = ((e) wi1Var).currentAccount;
            wqbVar4 = ((e) wi1Var).resourceProvider;
            l68 l68Var = new l68(0, i2, wqbVar4, parentActivity5);
            l68Var.setDivider(false);
            l68Var.setOnColorClick(new rfc(this) {
                public final ji1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    ji1 ji1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            wi1 wi1Var2 = ji1Var.c;
                            if (str == null) {
                                wi1Var2.G = wi1Var2.H;
                            } else if (str.equals("❌")) {
                                wi1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                wi1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                wi1Var2.G.settings.emoticon = str;
                            }
                            wi1Var2.e1(true);
                            wi1Var2.h1(true);
                            return;
                        default:
                            wi1 wi1Var3 = ji1Var.c;
                            wi1Var3.s = ((Integer) obj).intValue();
                            if (wi1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                wi1Var3.E = null;
                            }
                            wi1Var3.e1(true);
                            wi1Var3.i1();
                            wi1Var3.g1(true);
                            return;
                    }
                }
            });
            ui1Var = l68Var;
        } else if (i == 1) {
            FrameLayout pi1Var = new pi1(wi1Var, wi1Var.getParentActivity());
            ui1Var = pi1Var;
            if (wi1Var.d) {
                pi1Var.setTag(-33024);
                ui1Var = pi1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = wi1Var.getParentActivity();
            wqbVar3 = ((e) wi1Var).resourceProvider;
            ui1Var = new fh5(parentActivity6, wqbVar3);
        } else if (i == 9) {
            Activity parentActivity7 = wi1Var.getParentActivity();
            wqbVar2 = ((e) wi1Var).resourceProvider;
            ui1Var = new v58(wqbVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = wi1Var.getParentActivity();
            wqbVar = ((e) wi1Var).resourceProvider;
            xl4 xl4Var = new xl4(parentActivity8, wqbVar);
            xl4Var.setIsSingleCell(true);
            xl4Var.setViewType(35);
            ui1Var = xl4Var;
        } else {
            ui1Var = new job(wi1Var.getParentActivity());
        }
        return new xa9(ui1Var);
    }

    @Override
    public final void y(xa9 xa9Var) {
        View view = xa9Var.a;
        boolean z = view instanceof pi1;
        wi1 wi1Var = this.c;
        if (z) {
            oi1 oi1Var = ((pi1) view).b;
            TLRPC.EmojiStatus emojiStatus = wi1Var.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                oi1Var.c(oe7.a(emojiStatus), false);
                oi1Var.d(((TLRPC.TL_emojiStatusCollectible) wi1Var.E).pattern_document_id, true, false);
            } else {
                oi1Var.b(wi1Var.s, false);
                oi1Var.d(wi1Var.x, false, false);
            }
            oi1Var.e(fh3.f(wi1Var.E), fh3.A(wi1Var.E), false);
            oi1Var.setForum(wi1Var.V0());
            oi1Var.a(wi1Var.f);
        } else if (view instanceof vtb) {
            ((vtb) view).setOverrideBackground(wi1Var.I);
        } else {
            wi1.f1(view);
        }
    }
}
