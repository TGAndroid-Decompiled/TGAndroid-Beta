package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qi1 extends be9 {
    public final dj1 c;

    public qi1(dj1 dj1Var) {
        this.c = dj1Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        dj1 dj1Var = this.c;
        if (i == dj1Var.T) {
            return 0;
        }
        if (i == dj1Var.X) {
            return 2;
        }
        if (i == dj1Var.a0) {
            return 1;
        }
        if (i == dj1Var.U) {
            return 3;
        }
        if (i == dj1Var.c0) {
            return 4;
        }
        if (i != dj1Var.V && i != dj1Var.d0 && i != dj1Var.g0 && i != dj1Var.i0 && i != dj1Var.k0) {
            if (i != dj1Var.Y && i != dj1Var.f0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        dj1 dj1Var = this.c;
        long j = dj1Var.a;
        int i7 = ef9Var.f;
        View view = ef9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                atb atbVar = (atb) view;
                                atbVar.setFixedSize(0);
                                if (i == dj1Var.b0) {
                                    atbVar.setFixedSize(12);
                                    atbVar.setText("");
                                    return;
                                } else if (i == dj1Var.W) {
                                    atbVar.setText(fg6.M0(2131752269, null));
                                    return;
                                } else if (i == dj1Var.Z) {
                                    atbVar.setText(fg6.M0(dj1Var.R0(), null));
                                    return;
                                } else if (i == dj1Var.e0) {
                                    atbVar.setText(fg6.M0(dj1Var.O0(), null));
                                    return;
                                } else if (i == dj1Var.h0) {
                                    atbVar.setText(fg6.M0(dj1Var.I0(), null));
                                    return;
                                } else if (i == dj1Var.j0) {
                                    atbVar.setText(fg6.M0(dj1Var.E0(), null));
                                    return;
                                } else if (i == dj1Var.l0) {
                                    atbVar.setText(fg6.M0(dj1Var.P0(), null));
                                    return;
                                } else if (i == 0) {
                                    atbVar.setText("");
                                    atbVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        ri1 ri1Var = (ri1) view;
                        ri1Var.e = false;
                        tta ttaVar = ri1Var.a;
                        ri1Var.setWillNotDraw(true);
                        if (i == dj1Var.V) {
                            i6 = ((e) dj1Var).currentAccount;
                            ri1Var.a(i6, dj1Var.f, true);
                            ttaVar.l(fg6.M0(2131752268, null), false);
                            if (dj1Var.b < dj1Var.getMessagesController().n4.g2.f()) {
                                ri1Var.e(dj1Var.getMessagesController().n4.g2.f());
                            } else {
                                ri1Var.e(0);
                            }
                            ri1Var.c(dj1Var.n, false, false);
                            return;
                        } else if (i == dj1Var.d0) {
                            i5 = ((e) dj1Var).currentAccount;
                            ri1Var.a(i5, dj1Var.s, false);
                            ttaVar.l(fg6.M0(2131752282, null), false);
                            if (dj1Var.f0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ri1Var.e = z;
                            ri1Var.setWillNotDraw(!z);
                            if (dj1Var.b < dj1Var.N0()) {
                                ri1Var.e(dj1Var.N0());
                            } else {
                                ri1Var.e(0);
                            }
                            ri1Var.c(dj1Var.x, false, false);
                            return;
                        } else if (i == dj1Var.g0) {
                            i4 = ((e) dj1Var).currentAccount;
                            ri1Var.a(i4, dj1Var.s, false);
                            ttaVar.l(fg6.M0(dj1Var.K0(), null), false);
                            if (dj1Var.b < dj1Var.J0()) {
                                ri1Var.e(dj1Var.J0());
                            } else {
                                ri1Var.e(0);
                            }
                            ri1Var.c(ai3.f(dj1Var.E), ai3.A(dj1Var.E), false);
                            return;
                        } else if (i == dj1Var.i0) {
                            i3 = ((e) dj1Var).currentAccount;
                            ri1Var.a(i3, dj1Var.s, false);
                            ttaVar.l(fg6.M0(dj1Var.F0(), null), false);
                            if (dj1Var.b < dj1Var.L0()) {
                                ri1Var.e(dj1Var.L0());
                            } else {
                                ri1Var.e(0);
                            }
                            TLRPC.ChatFull N0 = dj1Var.getMessagesController().N0(-j);
                            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                                ri1Var.c(dj1Var.H0(stickerSet2), false, false);
                                return;
                            } else {
                                ri1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == dj1Var.k0) {
                            ttaVar.l(fg6.M0(dj1Var.Q0(), null), false);
                            ri1Var.e(0);
                            TLRPC.ChatFull N02 = dj1Var.getMessagesController().N0(-j);
                            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                                ri1Var.d(dj1Var.G0(stickerSet));
                                return;
                            } else {
                                ri1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    ksb ksbVar = (ksb) view;
                    if (i == dj1Var.f0) {
                        ksbVar.k(fg6.M0(2131752287, null), false);
                        return;
                    }
                    ksbVar.k(fg6.M0(dj1Var.T0(), null), false);
                    if (dj1Var.b < dj1Var.D0()) {
                        ksbVar.j(dj1Var.D0());
                        return;
                    } else {
                        ksbVar.j(0);
                        return;
                    }
                }
                ((sa8) view).a(dj1Var.s, false);
                return;
            }
            ((ui1) view).a(dj1Var.f, false);
            return;
        }
        wi1 wi1Var = (wi1) view;
        aa8 aa8Var = wi1Var.a;
        vi1 vi1Var = wi1Var.b;
        i2 = ((e) dj1Var).currentAccount;
        aa8Var.b(i2, dj1Var.s, false);
        vi1Var.b(dj1Var.s, false);
        vi1Var.d(dj1Var.x, false, false);
        vi1Var.setForum(dj1Var.V0());
        vi1Var.e(ai3.f(dj1Var.E), false, false);
        vi1Var.a(dj1Var.f);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        nvb nvbVar;
        nvb nvbVar2;
        nvb nvbVar3;
        int i2;
        nvb nvbVar4;
        int i3;
        nvb nvbVar5;
        bj1 bj1Var;
        nvb nvbVar6;
        int i4;
        nvb nvbVar7;
        fp5 fp5Var;
        nvb nvbVar8;
        int i5;
        dj1 dj1Var = this.c;
        if (i == 0) {
            Activity parentActivity = dj1Var.getParentActivity();
            fp5Var = ((e) dj1Var).parentLayout;
            int M0 = dj1Var.M0();
            long j = dj1Var.a;
            nvbVar8 = ((e) dj1Var).resourceProvider;
            myb mybVar = new myb(parentActivity, fp5Var, M0, j, nvbVar8);
            mybVar.G = true;
            mybVar.setImportantForAccessibility(4);
            mybVar.x = dj1Var;
            Drawable drawable = dj1Var.I;
            i5 = ((e) dj1Var).currentAccount;
            Drawable e = jt8.e(drawable, i5, dj1Var.G, dj1Var.K);
            dj1Var.I = e;
            mybVar.setOverrideBackground(e);
            bj1Var = mybVar;
        } else if (i == 2) {
            Activity parentActivity2 = dj1Var.getParentActivity();
            i4 = ((e) dj1Var).currentAccount;
            nvbVar7 = ((e) dj1Var).resourceProvider;
            bj1 bj1Var2 = new bj1(i4, nvbVar7, parentActivity2);
            bj1Var2.setWithRemovedStub(true);
            String h = vg2.h(dj1Var.G);
            if (h == null && dj1Var.G == null && dj1Var.H != null) {
                h = "❌";
            }
            bj1Var2.a(h, false);
            bj1Var2.setGalleryWallpaper(dj1Var.H);
            bj1Var2.setOnEmoticonSelected(new mkc(this) {
                public final qi1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    qi1 qi1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            dj1 dj1Var2 = qi1Var.c;
                            if (str == null) {
                                dj1Var2.G = dj1Var2.H;
                            } else if (str.equals("❌")) {
                                dj1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                dj1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                dj1Var2.G.settings.emoticon = str;
                            }
                            dj1Var2.e1(true);
                            dj1Var2.h1(true);
                            return;
                        default:
                            dj1 dj1Var3 = qi1Var.c;
                            dj1Var3.s = ((Integer) obj).intValue();
                            if (dj1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                dj1Var3.E = null;
                            }
                            dj1Var3.e1(true);
                            dj1Var3.i1();
                            dj1Var3.g1(true);
                            return;
                    }
                }
            });
            bj1Var = bj1Var2;
        } else if (i == 5) {
            bj1Var = new ksb(dj1Var.getParentActivity(), dj1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = dj1Var.getParentActivity();
            nvbVar6 = ((e) dj1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = nvbVar6;
            tta ttaVar = new tta(parentActivity3);
            frameLayout.a = ttaVar;
            ttaVar.setTextSize(16);
            qwb.W(ttaVar, svb.G6, nvbVar6);
            frameLayout.addView(ttaVar, n0f.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new hm(ul.M(24.0f), 13, frameLayout, false);
            bj1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = dj1Var.getParentActivity();
            i3 = ((e) dj1Var).currentAccount;
            nvbVar5 = ((e) dj1Var).resourceProvider;
            ui1 ui1Var = new ui1(i3, nvbVar5, parentActivity4);
            ui1Var.b.setOnItemClickListener(new l0(this, ui1Var, (byte) 6));
            bj1Var = ui1Var;
        } else if (i == 4) {
            Activity parentActivity5 = dj1Var.getParentActivity();
            i2 = ((e) dj1Var).currentAccount;
            nvbVar4 = ((e) dj1Var).resourceProvider;
            sa8 sa8Var = new sa8(0, i2, nvbVar4, parentActivity5);
            sa8Var.setDivider(false);
            sa8Var.setOnColorClick(new mkc(this) {
                public final qi1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    qi1 qi1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            dj1 dj1Var2 = qi1Var.c;
                            if (str == null) {
                                dj1Var2.G = dj1Var2.H;
                            } else if (str.equals("❌")) {
                                dj1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                dj1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                dj1Var2.G.settings.emoticon = str;
                            }
                            dj1Var2.e1(true);
                            dj1Var2.h1(true);
                            return;
                        default:
                            dj1 dj1Var3 = qi1Var.c;
                            dj1Var3.s = ((Integer) obj).intValue();
                            if (dj1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                dj1Var3.E = null;
                            }
                            dj1Var3.e1(true);
                            dj1Var3.i1();
                            dj1Var3.g1(true);
                            return;
                    }
                }
            });
            bj1Var = sa8Var;
        } else if (i == 1) {
            FrameLayout wi1Var = new wi1(dj1Var, dj1Var.getParentActivity());
            bj1Var = wi1Var;
            if (dj1Var.d) {
                wi1Var.setTag(-33024);
                bj1Var = wi1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = dj1Var.getParentActivity();
            nvbVar3 = ((e) dj1Var).resourceProvider;
            bj1Var = new vj5(parentActivity6, nvbVar3);
        } else if (i == 9) {
            Activity parentActivity7 = dj1Var.getParentActivity();
            nvbVar2 = ((e) dj1Var).resourceProvider;
            bj1Var = new ca8(nvbVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = dj1Var.getParentActivity();
            nvbVar = ((e) dj1Var).resourceProvider;
            wn4 wn4Var = new wn4(parentActivity8, nvbVar);
            wn4Var.setIsSingleCell(true);
            wn4Var.setViewType(35);
            bj1Var = wn4Var;
        } else {
            bj1Var = new atb(dj1Var.getParentActivity());
        }
        return new ef9(bj1Var);
    }

    @Override
    public final void y(ef9 ef9Var) {
        View view = ef9Var.a;
        boolean z = view instanceof wi1;
        dj1 dj1Var = this.c;
        if (z) {
            vi1 vi1Var = ((wi1) view).b;
            TLRPC.EmojiStatus emojiStatus = dj1Var.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                vi1Var.c(gh7.a(emojiStatus), false);
                vi1Var.d(((TLRPC.TL_emojiStatusCollectible) dj1Var.E).pattern_document_id, true, false);
            } else {
                vi1Var.b(dj1Var.s, false);
                vi1Var.d(dj1Var.x, false, false);
            }
            vi1Var.e(ai3.f(dj1Var.E), ai3.A(dj1Var.E), false);
            vi1Var.setForum(dj1Var.V0());
            vi1Var.a(dj1Var.f);
        } else if (view instanceof myb) {
            ((myb) view).setOverrideBackground(dj1Var.I);
        } else {
            dj1.f1(view);
        }
    }
}
