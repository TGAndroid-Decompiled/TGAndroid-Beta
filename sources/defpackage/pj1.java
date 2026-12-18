package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pj1 extends an9 {
    public final ck1 c;

    public pj1(ck1 ck1Var) {
        this.c = ck1Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
        ck1 ck1Var = this.c;
        if (i == ck1Var.W) {
            return 0;
        }
        if (i == ck1Var.a0) {
            return 2;
        }
        if (i == ck1Var.d0) {
            return 1;
        }
        if (i == ck1Var.X) {
            return 3;
        }
        if (i == ck1Var.f0) {
            return 4;
        }
        if (i != ck1Var.Y && i != ck1Var.g0 && i != ck1Var.j0 && i != ck1Var.l0 && i != ck1Var.n0) {
            if (i != ck1Var.b0 && i != ck1Var.i0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        ck1 ck1Var = this.c;
        long j = ck1Var.a;
        int i7 = co9Var.f;
        View view = co9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                r3c r3cVar = (r3c) view;
                                r3cVar.setFixedSize(0);
                                if (i == ck1Var.e0) {
                                    r3cVar.setFixedSize(12);
                                    r3cVar.setText("");
                                    return;
                                } else if (i == ck1Var.Z) {
                                    r3cVar.setText(on6.M0(2131752270, null));
                                    return;
                                } else if (i == ck1Var.c0) {
                                    r3cVar.setText(on6.M0(ck1Var.Z0(), null));
                                    return;
                                } else if (i == ck1Var.h0) {
                                    r3cVar.setText(on6.M0(ck1Var.W0(), null));
                                    return;
                                } else if (i == ck1Var.k0) {
                                    r3cVar.setText(on6.M0(ck1Var.Q0(), null));
                                    return;
                                } else if (i == ck1Var.m0) {
                                    r3cVar.setText(on6.M0(ck1Var.M0(), null));
                                    return;
                                } else if (i == ck1Var.o0) {
                                    r3cVar.setText(on6.M0(ck1Var.X0(), null));
                                    return;
                                } else if (i == 0) {
                                    r3cVar.setText("");
                                    r3cVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        qj1 qj1Var = (qj1) view;
                        qj1Var.e = false;
                        t3b t3bVar = qj1Var.a;
                        qj1Var.setWillNotDraw(true);
                        if (i == ck1Var.Y) {
                            i6 = ((e) ck1Var).currentAccount;
                            qj1Var.a(i6, ck1Var.f, true);
                            t3bVar.l(on6.M0(2131752269, null), false);
                            if (ck1Var.b < ck1Var.getMessagesController().q4.f2.f()) {
                                qj1Var.e(ck1Var.getMessagesController().q4.f2.f());
                            } else {
                                qj1Var.e(0);
                            }
                            qj1Var.c(ck1Var.n, false, false);
                            return;
                        } else if (i == ck1Var.g0) {
                            i5 = ((e) ck1Var).currentAccount;
                            qj1Var.a(i5, ck1Var.s, false);
                            t3bVar.l(on6.M0(2131752283, null), false);
                            if (ck1Var.i0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            qj1Var.e = z;
                            qj1Var.setWillNotDraw(!z);
                            if (ck1Var.b < ck1Var.V0()) {
                                qj1Var.e(ck1Var.V0());
                            } else {
                                qj1Var.e(0);
                            }
                            qj1Var.c(ck1Var.x, false, false);
                            return;
                        } else if (i == ck1Var.j0) {
                            i4 = ((e) ck1Var).currentAccount;
                            qj1Var.a(i4, ck1Var.s, false);
                            t3bVar.l(on6.M0(ck1Var.S0(), null), false);
                            if (ck1Var.b < ck1Var.R0()) {
                                qj1Var.e(ck1Var.R0());
                            } else {
                                qj1Var.e(0);
                            }
                            qj1Var.c(gl3.f(ck1Var.H), gl3.A(ck1Var.H), false);
                            return;
                        } else if (i == ck1Var.l0) {
                            i3 = ((e) ck1Var).currentAccount;
                            qj1Var.a(i3, ck1Var.s, false);
                            t3bVar.l(on6.M0(ck1Var.N0(), null), false);
                            if (ck1Var.b < ck1Var.T0()) {
                                qj1Var.e(ck1Var.T0());
                            } else {
                                qj1Var.e(0);
                            }
                            TLRPC.ChatFull N0 = ck1Var.getMessagesController().N0(-j);
                            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                                qj1Var.c(ck1Var.P0(stickerSet2), false, false);
                                return;
                            } else {
                                qj1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == ck1Var.n0) {
                            t3bVar.l(on6.M0(ck1Var.Y0(), null), false);
                            qj1Var.e(0);
                            TLRPC.ChatFull N02 = ck1Var.getMessagesController().N0(-j);
                            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                                qj1Var.d(ck1Var.O0(stickerSet));
                                return;
                            } else {
                                qj1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    b3c b3cVar = (b3c) view;
                    if (i == ck1Var.i0) {
                        b3cVar.k(on6.M0(2131752288, null), false);
                        return;
                    }
                    b3cVar.k(on6.M0(ck1Var.b1(), null), false);
                    if (ck1Var.b < ck1Var.L0()) {
                        b3cVar.j(ck1Var.L0());
                        return;
                    } else {
                        b3cVar.j(0);
                        return;
                    }
                }
                ((mj8) view).a(ck1Var.s, false);
                return;
            }
            ((tj1) view).a(ck1Var.f, false);
            return;
        }
        vj1 vj1Var = (vj1) view;
        vi8 vi8Var = vj1Var.a;
        uj1 uj1Var = vj1Var.b;
        i2 = ((e) ck1Var).currentAccount;
        vi8Var.b(i2, ck1Var.s, false);
        uj1Var.b(ck1Var.s, false);
        uj1Var.d(ck1Var.x, false, false);
        uj1Var.setForum(ck1Var.d1());
        uj1Var.e(gl3.f(ck1Var.H), false, false);
        uj1Var.a(ck1Var.f);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3;
        int i2;
        f6c f6cVar4;
        int i3;
        f6c f6cVar5;
        ak1 ak1Var;
        f6c f6cVar6;
        int i4;
        f6c f6cVar7;
        aw5 aw5Var;
        f6c f6cVar8;
        int i5;
        ck1 ck1Var = this.c;
        if (i == 0) {
            Activity parentActivity = ck1Var.getParentActivity();
            aw5Var = ((e) ck1Var).parentLayout;
            int U0 = ck1Var.U0();
            long j = ck1Var.a;
            f6cVar8 = ((e) ck1Var).resourceProvider;
            k9c k9cVar = new k9c(parentActivity, aw5Var, U0, j, f6cVar8);
            k9cVar.L = true;
            k9cVar.setImportantForAccessibility(4);
            k9cVar.y = ck1Var;
            Drawable drawable = ck1Var.L;
            i5 = ((e) ck1Var).currentAccount;
            Drawable e = f29.e(drawable, i5, ck1Var.J, ck1Var.N);
            ck1Var.L = e;
            k9cVar.setOverrideBackground(e);
            ak1Var = k9cVar;
        } else if (i == 2) {
            Activity parentActivity2 = ck1Var.getParentActivity();
            i4 = ((e) ck1Var).currentAccount;
            f6cVar7 = ((e) ck1Var).resourceProvider;
            ak1 ak1Var2 = new ak1(i4, f6cVar7, parentActivity2);
            ak1Var2.setWithRemovedStub(true);
            String h = ki2.h(ck1Var.J);
            if (h == null && ck1Var.J == null && ck1Var.K != null) {
                h = "❌";
            }
            ak1Var2.a(h, false);
            ak1Var2.setGalleryWallpaper(ck1Var.K);
            ak1Var2.setOnEmoticonSelected(new yvc(this) {
                public final pj1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    pj1 pj1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            ck1 ck1Var2 = pj1Var.c;
                            if (str == null) {
                                ck1Var2.J = ck1Var2.K;
                            } else if (str.equals("❌")) {
                                ck1Var2.J = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                ck1Var2.J = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                ck1Var2.J.settings.emoticon = str;
                            }
                            ck1Var2.m1(true);
                            ck1Var2.p1(true);
                            return;
                        default:
                            ck1 ck1Var3 = pj1Var.c;
                            ck1Var3.s = ((Integer) obj).intValue();
                            if (ck1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                ck1Var3.H = null;
                            }
                            ck1Var3.m1(true);
                            ck1Var3.q1();
                            ck1Var3.o1(true);
                            return;
                    }
                }
            });
            ak1Var = ak1Var2;
        } else if (i == 5) {
            ak1Var = new b3c(ck1Var.getParentActivity(), ck1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = ck1Var.getParentActivity();
            f6cVar6 = ((e) ck1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = f6cVar6;
            t3b t3bVar = new t3b(parentActivity3);
            frameLayout.a = t3bVar;
            t3bVar.setTextSize(16);
            m7c.W(t3bVar, j6c.A6, f6cVar6);
            frameLayout.addView(t3bVar, zdf.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new pm(cm.M(24.0f), 13, frameLayout, false);
            ak1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = ck1Var.getParentActivity();
            i3 = ((e) ck1Var).currentAccount;
            f6cVar5 = ((e) ck1Var).resourceProvider;
            tj1 tj1Var = new tj1(i3, f6cVar5, parentActivity4);
            tj1Var.b.setOnItemClickListener(new k0(this, tj1Var, (byte) 6));
            ak1Var = tj1Var;
        } else if (i == 4) {
            Activity parentActivity5 = ck1Var.getParentActivity();
            i2 = ((e) ck1Var).currentAccount;
            f6cVar4 = ((e) ck1Var).resourceProvider;
            mj8 mj8Var = new mj8(0, i2, f6cVar4, parentActivity5);
            mj8Var.setDivider(false);
            mj8Var.setOnColorClick(new yvc(this) {
                public final pj1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    pj1 pj1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            ck1 ck1Var2 = pj1Var.c;
                            if (str == null) {
                                ck1Var2.J = ck1Var2.K;
                            } else if (str.equals("❌")) {
                                ck1Var2.J = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                ck1Var2.J = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                ck1Var2.J.settings.emoticon = str;
                            }
                            ck1Var2.m1(true);
                            ck1Var2.p1(true);
                            return;
                        default:
                            ck1 ck1Var3 = pj1Var.c;
                            ck1Var3.s = ((Integer) obj).intValue();
                            if (ck1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                ck1Var3.H = null;
                            }
                            ck1Var3.m1(true);
                            ck1Var3.q1();
                            ck1Var3.o1(true);
                            return;
                    }
                }
            });
            ak1Var = mj8Var;
        } else if (i == 1) {
            FrameLayout vj1Var = new vj1(ck1Var, ck1Var.getParentActivity());
            ak1Var = vj1Var;
            if (ck1Var.d) {
                vj1Var.setTag(-33024);
                ak1Var = vj1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = ck1Var.getParentActivity();
            f6cVar3 = ((e) ck1Var).resourceProvider;
            ak1Var = new qq5(parentActivity6, f6cVar3);
        } else if (i == 9) {
            Activity parentActivity7 = ck1Var.getParentActivity();
            f6cVar2 = ((e) ck1Var).resourceProvider;
            ak1Var = new xi8(f6cVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = ck1Var.getParentActivity();
            f6cVar = ((e) ck1Var).resourceProvider;
            js4 js4Var = new js4(parentActivity8, f6cVar);
            js4Var.setIsSingleCell(true);
            js4Var.setViewType(35);
            ak1Var = js4Var;
        } else {
            ak1Var = new r3c(ck1Var.getParentActivity());
        }
        return new co9(ak1Var);
    }

    @Override
    public final void y(co9 co9Var) {
        View view = co9Var.a;
        boolean z = view instanceof vj1;
        ck1 ck1Var = this.c;
        if (z) {
            uj1 uj1Var = ((vj1) view).b;
            TLRPC.EmojiStatus emojiStatus = ck1Var.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                uj1Var.c(uo7.a(emojiStatus), false);
                uj1Var.d(((TLRPC.TL_emojiStatusCollectible) ck1Var.H).pattern_document_id, true, false);
            } else {
                uj1Var.b(ck1Var.s, false);
                uj1Var.d(ck1Var.x, false, false);
            }
            uj1Var.e(gl3.f(ck1Var.H), gl3.A(ck1Var.H), false);
            uj1Var.setForum(ck1Var.d1());
            uj1Var.a(ck1Var.f);
        } else if (view instanceof k9c) {
            ((k9c) view).setOverrideBackground(ck1Var.L);
        } else {
            ck1.n1(view);
        }
    }
}
