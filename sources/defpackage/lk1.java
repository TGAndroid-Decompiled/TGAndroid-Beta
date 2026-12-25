package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lk1 extends tn9 {
    public final yk1 c;

    public lk1(yk1 yk1Var) {
        this.c = yk1Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 5 && i != 6) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.c.V;
    }

    @Override
    public final int d(int i) {
        yk1 yk1Var = this.c;
        if (i == yk1Var.W) {
            return 0;
        }
        if (i == yk1Var.a0) {
            return 2;
        }
        if (i == yk1Var.d0) {
            return 1;
        }
        if (i == yk1Var.X) {
            return 3;
        }
        if (i == yk1Var.f0) {
            return 4;
        }
        if (i != yk1Var.Y && i != yk1Var.g0 && i != yk1Var.j0 && i != yk1Var.l0 && i != yk1Var.n0) {
            if (i != yk1Var.b0 && i != yk1Var.i0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        yk1 yk1Var = this.c;
        long j = yk1Var.a;
        int i7 = vo9Var.f;
        View view = vo9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                m4c m4cVar = (m4c) view;
                                m4cVar.setFixedSize(0);
                                if (i == yk1Var.e0) {
                                    m4cVar.setFixedSize(12);
                                    m4cVar.setText("");
                                    return;
                                } else if (i == yk1Var.Z) {
                                    m4cVar.setText(uo6.M0(2131752235, null));
                                    return;
                                } else if (i == yk1Var.c0) {
                                    m4cVar.setText(uo6.M0(yk1Var.Z0(), null));
                                    return;
                                } else if (i == yk1Var.h0) {
                                    m4cVar.setText(uo6.M0(yk1Var.W0(), null));
                                    return;
                                } else if (i == yk1Var.k0) {
                                    m4cVar.setText(uo6.M0(yk1Var.Q0(), null));
                                    return;
                                } else if (i == yk1Var.m0) {
                                    m4cVar.setText(uo6.M0(yk1Var.M0(), null));
                                    return;
                                } else if (i == yk1Var.o0) {
                                    m4cVar.setText(uo6.M0(yk1Var.X0(), null));
                                    return;
                                } else if (i == 0) {
                                    m4cVar.setText("");
                                    m4cVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        mk1 mk1Var = (mk1) view;
                        mk1Var.e = false;
                        q4b q4bVar = mk1Var.a;
                        mk1Var.setWillNotDraw(true);
                        if (i == yk1Var.Y) {
                            i6 = ((e) yk1Var).currentAccount;
                            mk1Var.a(i6, yk1Var.f, true);
                            q4bVar.l(uo6.M0(2131752234, null), false);
                            if (yk1Var.b < yk1Var.getMessagesController().r4.k2.f()) {
                                mk1Var.e(yk1Var.getMessagesController().r4.k2.f());
                            } else {
                                mk1Var.e(0);
                            }
                            mk1Var.c(yk1Var.n, false, false);
                            return;
                        } else if (i == yk1Var.g0) {
                            i5 = ((e) yk1Var).currentAccount;
                            mk1Var.a(i5, yk1Var.s, false);
                            q4bVar.l(uo6.M0(2131752248, null), false);
                            if (yk1Var.i0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            mk1Var.e = z;
                            mk1Var.setWillNotDraw(!z);
                            if (yk1Var.b < yk1Var.V0()) {
                                mk1Var.e(yk1Var.V0());
                            } else {
                                mk1Var.e(0);
                            }
                            mk1Var.c(yk1Var.x, false, false);
                            return;
                        } else if (i == yk1Var.j0) {
                            i4 = ((e) yk1Var).currentAccount;
                            mk1Var.a(i4, yk1Var.s, false);
                            q4bVar.l(uo6.M0(yk1Var.S0(), null), false);
                            if (yk1Var.b < yk1Var.R0()) {
                                mk1Var.e(yk1Var.R0());
                            } else {
                                mk1Var.e(0);
                            }
                            mk1Var.c(im3.f(yk1Var.H), im3.A(yk1Var.H), false);
                            return;
                        } else if (i == yk1Var.l0) {
                            i3 = ((e) yk1Var).currentAccount;
                            mk1Var.a(i3, yk1Var.s, false);
                            q4bVar.l(uo6.M0(yk1Var.N0(), null), false);
                            if (yk1Var.b < yk1Var.T0()) {
                                mk1Var.e(yk1Var.T0());
                            } else {
                                mk1Var.e(0);
                            }
                            TLRPC.ChatFull P0 = yk1Var.getMessagesController().P0(-j);
                            if (P0 != null && (stickerSet2 = P0.emojiset) != null) {
                                mk1Var.c(yk1Var.P0(stickerSet2), false, false);
                                return;
                            } else {
                                mk1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == yk1Var.n0) {
                            q4bVar.l(uo6.M0(yk1Var.Y0(), null), false);
                            mk1Var.e(0);
                            TLRPC.ChatFull P02 = yk1Var.getMessagesController().P0(-j);
                            if (P02 != null && (stickerSet = P02.stickerset) != null) {
                                mk1Var.d(yk1Var.O0(stickerSet));
                                return;
                            } else {
                                mk1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    w3c w3cVar = (w3c) view;
                    if (i == yk1Var.i0) {
                        w3cVar.k(uo6.M0(2131752253, null), false);
                        return;
                    }
                    w3cVar.k(uo6.M0(yk1Var.b1(), null), false);
                    if (yk1Var.b < yk1Var.L0()) {
                        w3cVar.j(yk1Var.L0());
                        return;
                    } else {
                        w3cVar.j(0);
                        return;
                    }
                }
                ((yj8) view).a(yk1Var.s, false);
                return;
            }
            ((pk1) view).a(yk1Var.f, false);
            return;
        }
        rk1 rk1Var = (rk1) view;
        gj8 gj8Var = rk1Var.a;
        qk1 qk1Var = rk1Var.b;
        i2 = ((e) yk1Var).currentAccount;
        gj8Var.b(i2, yk1Var.s, false);
        qk1Var.b(yk1Var.s, false);
        qk1Var.d(yk1Var.x, false, false);
        qk1Var.setForum(yk1Var.d1());
        qk1Var.e(im3.f(yk1Var.H), false, false);
        qk1Var.a(yk1Var.f);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        z6c z6cVar;
        z6c z6cVar2;
        z6c z6cVar3;
        int i2;
        z6c z6cVar4;
        int i3;
        z6c z6cVar5;
        wk1 wk1Var;
        z6c z6cVar6;
        int i4;
        z6c z6cVar7;
        dx5 dx5Var;
        z6c z6cVar8;
        int i5;
        yk1 yk1Var = this.c;
        if (i == 0) {
            Activity parentActivity = yk1Var.getParentActivity();
            dx5Var = ((e) yk1Var).parentLayout;
            int U0 = yk1Var.U0();
            long j = yk1Var.a;
            z6cVar8 = ((e) yk1Var).resourceProvider;
            dac dacVar = new dac(parentActivity, dx5Var, U0, j, z6cVar8);
            dacVar.L = true;
            dacVar.setImportantForAccessibility(4);
            dacVar.y = yk1Var;
            Drawable drawable = yk1Var.L;
            i5 = ((e) yk1Var).currentAccount;
            Drawable e = s29.e(drawable, i5, yk1Var.J, yk1Var.N);
            yk1Var.L = e;
            dacVar.setOverrideBackground(e);
            wk1Var = dacVar;
        } else if (i == 2) {
            Activity parentActivity2 = yk1Var.getParentActivity();
            i4 = ((e) yk1Var).currentAccount;
            z6cVar7 = ((e) yk1Var).resourceProvider;
            wk1 wk1Var2 = new wk1(i4, z6cVar7, parentActivity2);
            wk1Var2.setWithRemovedStub(true);
            String h = mj2.h(yk1Var.J);
            if (h == null && yk1Var.J == null && yk1Var.K != null) {
                h = "❌";
            }
            wk1Var2.a(h, false);
            wk1Var2.setGalleryWallpaper(yk1Var.K);
            wk1Var2.setOnEmoticonSelected(new cxc(this) {
                public final lk1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    lk1 lk1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            yk1 yk1Var2 = lk1Var.c;
                            if (str == null) {
                                yk1Var2.J = yk1Var2.K;
                            } else if (str.equals("❌")) {
                                yk1Var2.J = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                yk1Var2.J = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                yk1Var2.J.settings.emoticon = str;
                            }
                            yk1Var2.m1(true);
                            yk1Var2.p1(true);
                            return;
                        default:
                            yk1 yk1Var3 = lk1Var.c;
                            yk1Var3.s = ((Integer) obj).intValue();
                            if (yk1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                yk1Var3.H = null;
                            }
                            yk1Var3.m1(true);
                            yk1Var3.q1();
                            yk1Var3.o1(true);
                            return;
                    }
                }
            });
            wk1Var = wk1Var2;
        } else if (i == 5) {
            wk1Var = new w3c(yk1Var.getParentActivity(), yk1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = yk1Var.getParentActivity();
            z6cVar6 = ((e) yk1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = z6cVar6;
            q4b q4bVar = new q4b(parentActivity3);
            frameLayout.a = q4bVar;
            q4bVar.setTextSize(16);
            f8c.W(q4bVar, d7c.A6, z6cVar6);
            frameLayout.addView(q4bVar, eff.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new pn(cn.M(24.0f), 13, frameLayout, false);
            wk1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = yk1Var.getParentActivity();
            i3 = ((e) yk1Var).currentAccount;
            z6cVar5 = ((e) yk1Var).resourceProvider;
            pk1 pk1Var = new pk1(i3, z6cVar5, parentActivity4);
            pk1Var.b.setOnItemClickListener(new k0(this, pk1Var, (byte) 6));
            wk1Var = pk1Var;
        } else if (i == 4) {
            Activity parentActivity5 = yk1Var.getParentActivity();
            i2 = ((e) yk1Var).currentAccount;
            z6cVar4 = ((e) yk1Var).resourceProvider;
            yj8 yj8Var = new yj8(0, i2, z6cVar4, parentActivity5);
            yj8Var.setDivider(false);
            yj8Var.setOnColorClick(new cxc(this) {
                public final lk1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    lk1 lk1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            yk1 yk1Var2 = lk1Var.c;
                            if (str == null) {
                                yk1Var2.J = yk1Var2.K;
                            } else if (str.equals("❌")) {
                                yk1Var2.J = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                yk1Var2.J = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                yk1Var2.J.settings.emoticon = str;
                            }
                            yk1Var2.m1(true);
                            yk1Var2.p1(true);
                            return;
                        default:
                            yk1 yk1Var3 = lk1Var.c;
                            yk1Var3.s = ((Integer) obj).intValue();
                            if (yk1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                yk1Var3.H = null;
                            }
                            yk1Var3.m1(true);
                            yk1Var3.q1();
                            yk1Var3.o1(true);
                            return;
                    }
                }
            });
            wk1Var = yj8Var;
        } else if (i == 1) {
            FrameLayout rk1Var = new rk1(yk1Var, yk1Var.getParentActivity());
            wk1Var = rk1Var;
            if (yk1Var.d) {
                rk1Var.setTag(-33024);
                wk1Var = rk1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = yk1Var.getParentActivity();
            z6cVar3 = ((e) yk1Var).resourceProvider;
            wk1Var = new tr5(parentActivity6, z6cVar3);
        } else if (i == 9) {
            Activity parentActivity7 = yk1Var.getParentActivity();
            z6cVar2 = ((e) yk1Var).resourceProvider;
            wk1Var = new ij8(z6cVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = yk1Var.getParentActivity();
            z6cVar = ((e) yk1Var).resourceProvider;
            nt4 nt4Var = new nt4(parentActivity8, z6cVar);
            nt4Var.setIsSingleCell(true);
            nt4Var.setViewType(35);
            wk1Var = nt4Var;
        } else {
            wk1Var = new m4c(yk1Var.getParentActivity());
        }
        return new vo9(wk1Var);
    }

    @Override
    public final void y(vo9 vo9Var) {
        View view = vo9Var.a;
        boolean z = view instanceof rk1;
        yk1 yk1Var = this.c;
        if (z) {
            qk1 qk1Var = ((rk1) view).b;
            TLRPC.EmojiStatus emojiStatus = yk1Var.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                qk1Var.c(sp7.a(emojiStatus), false);
                qk1Var.d(((TLRPC.TL_emojiStatusCollectible) yk1Var.H).pattern_document_id, true, false);
            } else {
                qk1Var.b(yk1Var.s, false);
                qk1Var.d(yk1Var.x, false, false);
            }
            qk1Var.e(im3.f(yk1Var.H), im3.A(yk1Var.H), false);
            qk1Var.setForum(yk1Var.d1());
            qk1Var.a(yk1Var.f);
        } else if (view instanceof dac) {
            ((dac) view).setOverrideBackground(yk1Var.L);
        } else {
            yk1.n1(view);
        }
    }
}
