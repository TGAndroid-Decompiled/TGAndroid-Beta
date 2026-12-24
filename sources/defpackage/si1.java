package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class si1 extends ai9 {
    public final fj1 c;

    public si1(fj1 fj1Var) {
        this.c = fj1Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
        fj1 fj1Var = this.c;
        if (i == fj1Var.T) {
            return 0;
        }
        if (i == fj1Var.X) {
            return 2;
        }
        if (i == fj1Var.a0) {
            return 1;
        }
        if (i == fj1Var.U) {
            return 3;
        }
        if (i == fj1Var.c0) {
            return 4;
        }
        if (i != fj1Var.V && i != fj1Var.d0 && i != fj1Var.g0 && i != fj1Var.i0 && i != fj1Var.k0) {
            if (i != fj1Var.Y && i != fj1Var.f0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        fj1 fj1Var = this.c;
        long j = fj1Var.a;
        int i7 = cj9Var.f;
        View view = cj9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                wxb wxbVar = (wxb) view;
                                wxbVar.setFixedSize(0);
                                if (i == fj1Var.b0) {
                                    wxbVar.setFixedSize(12);
                                    wxbVar.setText("");
                                    return;
                                } else if (i == fj1Var.W) {
                                    wxbVar.setText(wi6.M0(2131752267, null));
                                    return;
                                } else if (i == fj1Var.Z) {
                                    wxbVar.setText(wi6.M0(fj1Var.S0(), null));
                                    return;
                                } else if (i == fj1Var.e0) {
                                    wxbVar.setText(wi6.M0(fj1Var.P0(), null));
                                    return;
                                } else if (i == fj1Var.h0) {
                                    wxbVar.setText(wi6.M0(fj1Var.J0(), null));
                                    return;
                                } else if (i == fj1Var.j0) {
                                    wxbVar.setText(wi6.M0(fj1Var.F0(), null));
                                    return;
                                } else if (i == fj1Var.l0) {
                                    wxbVar.setText(wi6.M0(fj1Var.Q0(), null));
                                    return;
                                } else if (i == 0) {
                                    wxbVar.setText("");
                                    wxbVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        ti1 ti1Var = (ti1) view;
                        ti1Var.e = false;
                        xxa xxaVar = ti1Var.a;
                        ti1Var.setWillNotDraw(true);
                        if (i == fj1Var.V) {
                            i6 = ((e) fj1Var).currentAccount;
                            ti1Var.a(i6, fj1Var.f, true);
                            xxaVar.l(wi6.M0(2131752266, null), false);
                            if (fj1Var.b < fj1Var.getMessagesController().n4.k2.f()) {
                                ti1Var.e(fj1Var.getMessagesController().n4.k2.f());
                            } else {
                                ti1Var.e(0);
                            }
                            ti1Var.c(fj1Var.n, false, false);
                            return;
                        } else if (i == fj1Var.d0) {
                            i5 = ((e) fj1Var).currentAccount;
                            ti1Var.a(i5, fj1Var.s, false);
                            xxaVar.l(wi6.M0(2131752280, null), false);
                            if (fj1Var.f0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ti1Var.e = z;
                            ti1Var.setWillNotDraw(!z);
                            if (fj1Var.b < fj1Var.O0()) {
                                ti1Var.e(fj1Var.O0());
                            } else {
                                ti1Var.e(0);
                            }
                            ti1Var.c(fj1Var.x, false, false);
                            return;
                        } else if (i == fj1Var.g0) {
                            i4 = ((e) fj1Var).currentAccount;
                            ti1Var.a(i4, fj1Var.s, false);
                            xxaVar.l(wi6.M0(fj1Var.L0(), null), false);
                            if (fj1Var.b < fj1Var.K0()) {
                                ti1Var.e(fj1Var.K0());
                            } else {
                                ti1Var.e(0);
                            }
                            ti1Var.c(qi3.f(fj1Var.E), qi3.A(fj1Var.E), false);
                            return;
                        } else if (i == fj1Var.i0) {
                            i3 = ((e) fj1Var).currentAccount;
                            ti1Var.a(i3, fj1Var.s, false);
                            xxaVar.l(wi6.M0(fj1Var.G0(), null), false);
                            if (fj1Var.b < fj1Var.M0()) {
                                ti1Var.e(fj1Var.M0());
                            } else {
                                ti1Var.e(0);
                            }
                            TLRPC.ChatFull N0 = fj1Var.getMessagesController().N0(-j);
                            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                                ti1Var.c(fj1Var.I0(stickerSet2), false, false);
                                return;
                            } else {
                                ti1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == fj1Var.k0) {
                            xxaVar.l(wi6.M0(fj1Var.R0(), null), false);
                            ti1Var.e(0);
                            TLRPC.ChatFull N02 = fj1Var.getMessagesController().N0(-j);
                            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                                ti1Var.d(fj1Var.H0(stickerSet));
                                return;
                            } else {
                                ti1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    gxb gxbVar = (gxb) view;
                    if (i == fj1Var.f0) {
                        gxbVar.k(wi6.M0(2131752285, null), false);
                        return;
                    }
                    gxbVar.k(wi6.M0(fj1Var.U0(), null), false);
                    if (fj1Var.b < fj1Var.E0()) {
                        gxbVar.j(fj1Var.E0());
                        return;
                    } else {
                        gxbVar.j(0);
                        return;
                    }
                }
                ((ke8) view).a(fj1Var.s, false);
                return;
            }
            ((wi1) view).a(fj1Var.f, false);
            return;
        }
        yi1 yi1Var = (yi1) view;
        td8 td8Var = yi1Var.a;
        xi1 xi1Var = yi1Var.b;
        i2 = ((e) fj1Var).currentAccount;
        td8Var.b(i2, fj1Var.s, false);
        xi1Var.b(fj1Var.s, false);
        xi1Var.d(fj1Var.x, false, false);
        xi1Var.setForum(fj1Var.W0());
        xi1Var.e(qi3.f(fj1Var.E), false, false);
        xi1Var.a(fj1Var.f);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        k0c k0cVar;
        k0c k0cVar2;
        k0c k0cVar3;
        int i2;
        k0c k0cVar4;
        int i3;
        k0c k0cVar5;
        dj1 dj1Var;
        k0c k0cVar6;
        int i4;
        k0c k0cVar7;
        tr5 tr5Var;
        k0c k0cVar8;
        int i5;
        fj1 fj1Var = this.c;
        if (i == 0) {
            Activity parentActivity = fj1Var.getParentActivity();
            tr5Var = ((e) fj1Var).parentLayout;
            int N0 = fj1Var.N0();
            long j = fj1Var.a;
            k0cVar8 = ((e) fj1Var).resourceProvider;
            p3c p3cVar = new p3c(parentActivity, tr5Var, N0, j, k0cVar8);
            p3cVar.I = true;
            p3cVar.setImportantForAccessibility(4);
            p3cVar.y = fj1Var;
            Drawable drawable = fj1Var.I;
            i5 = ((e) fj1Var).currentAccount;
            Drawable e = cx8.e(drawable, i5, fj1Var.G, fj1Var.K);
            fj1Var.I = e;
            p3cVar.setOverrideBackground(e);
            dj1Var = p3cVar;
        } else if (i == 2) {
            Activity parentActivity2 = fj1Var.getParentActivity();
            i4 = ((e) fj1Var).currentAccount;
            k0cVar7 = ((e) fj1Var).resourceProvider;
            dj1 dj1Var2 = new dj1(i4, k0cVar7, parentActivity2);
            dj1Var2.setWithRemovedStub(true);
            String h = hh2.h(fj1Var.G);
            if (h == null && fj1Var.G == null && fj1Var.H != null) {
                h = "❌";
            }
            dj1Var2.a(h, false);
            dj1Var2.setGalleryWallpaper(fj1Var.H);
            dj1Var2.setOnEmoticonSelected(new cqc(this) {
                public final si1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    si1 si1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            fj1 fj1Var2 = si1Var.c;
                            if (str == null) {
                                fj1Var2.G = fj1Var2.H;
                            } else if (str.equals("❌")) {
                                fj1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                fj1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                fj1Var2.G.settings.emoticon = str;
                            }
                            fj1Var2.f1(true);
                            fj1Var2.i1(true);
                            return;
                        default:
                            fj1 fj1Var3 = si1Var.c;
                            fj1Var3.s = ((Integer) obj).intValue();
                            if (fj1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                fj1Var3.E = null;
                            }
                            fj1Var3.f1(true);
                            fj1Var3.j1();
                            fj1Var3.h1(true);
                            return;
                    }
                }
            });
            dj1Var = dj1Var2;
        } else if (i == 5) {
            dj1Var = new gxb(fj1Var.getParentActivity(), fj1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = fj1Var.getParentActivity();
            k0cVar6 = ((e) fj1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = k0cVar6;
            xxa xxaVar = new xxa(parentActivity3);
            frameLayout.a = xxaVar;
            xxaVar.setTextSize(16);
            r1c.W(xxaVar, p0c.A6, k0cVar6);
            frameLayout.addView(xxaVar, n6f.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new om(bm.M(24.0f), 13, frameLayout, false);
            dj1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = fj1Var.getParentActivity();
            i3 = ((e) fj1Var).currentAccount;
            k0cVar5 = ((e) fj1Var).resourceProvider;
            wi1 wi1Var = new wi1(i3, k0cVar5, parentActivity4);
            wi1Var.b.setOnItemClickListener(new l0(this, wi1Var, (byte) 6));
            dj1Var = wi1Var;
        } else if (i == 4) {
            Activity parentActivity5 = fj1Var.getParentActivity();
            i2 = ((e) fj1Var).currentAccount;
            k0cVar4 = ((e) fj1Var).resourceProvider;
            ke8 ke8Var = new ke8(0, i2, k0cVar4, parentActivity5);
            ke8Var.setDivider(false);
            ke8Var.setOnColorClick(new cqc(this) {
                public final si1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    si1 si1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            fj1 fj1Var2 = si1Var.c;
                            if (str == null) {
                                fj1Var2.G = fj1Var2.H;
                            } else if (str.equals("❌")) {
                                fj1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                fj1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                fj1Var2.G.settings.emoticon = str;
                            }
                            fj1Var2.f1(true);
                            fj1Var2.i1(true);
                            return;
                        default:
                            fj1 fj1Var3 = si1Var.c;
                            fj1Var3.s = ((Integer) obj).intValue();
                            if (fj1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                fj1Var3.E = null;
                            }
                            fj1Var3.f1(true);
                            fj1Var3.j1();
                            fj1Var3.h1(true);
                            return;
                    }
                }
            });
            dj1Var = ke8Var;
        } else if (i == 1) {
            FrameLayout yi1Var = new yi1(fj1Var, fj1Var.getParentActivity());
            dj1Var = yi1Var;
            if (fj1Var.d) {
                yi1Var.setTag(-33024);
                dj1Var = yi1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = fj1Var.getParentActivity();
            k0cVar3 = ((e) fj1Var).resourceProvider;
            dj1Var = new jm5(parentActivity6, k0cVar3);
        } else if (i == 9) {
            Activity parentActivity7 = fj1Var.getParentActivity();
            k0cVar2 = ((e) fj1Var).resourceProvider;
            dj1Var = new vd8(k0cVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = fj1Var.getParentActivity();
            k0cVar = ((e) fj1Var).resourceProvider;
            po4 po4Var = new po4(parentActivity8, k0cVar);
            po4Var.setIsSingleCell(true);
            po4Var.setViewType(35);
            dj1Var = po4Var;
        } else {
            dj1Var = new wxb(fj1Var.getParentActivity());
        }
        return new cj9(dj1Var);
    }

    @Override
    public final void y(cj9 cj9Var) {
        View view = cj9Var.a;
        boolean z = view instanceof yi1;
        fj1 fj1Var = this.c;
        if (z) {
            xi1 xi1Var = ((yi1) view).b;
            TLRPC.EmojiStatus emojiStatus = fj1Var.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                xi1Var.c(fk7.a(emojiStatus), false);
                xi1Var.d(((TLRPC.TL_emojiStatusCollectible) fj1Var.E).pattern_document_id, true, false);
            } else {
                xi1Var.b(fj1Var.s, false);
                xi1Var.d(fj1Var.x, false, false);
            }
            xi1Var.e(qi3.f(fj1Var.E), qi3.A(fj1Var.E), false);
            xi1Var.setForum(fj1Var.W0());
            xi1Var.a(fj1Var.f);
        } else if (view instanceof p3c) {
            ((p3c) view).setOverrideBackground(fj1Var.I);
        } else {
            fj1.g1(view);
        }
    }
}
