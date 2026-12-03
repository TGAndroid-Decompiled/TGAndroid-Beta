package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class fcb implements dib {
    public final mc9 a;
    public final ww8 b;
    public final int[] c;
    public final boolean d;
    public ecb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public fcb(mc9 mc9Var, boolean z) {
        this.c = new int[2];
        this.a = mc9Var;
        this.d = z;
        this.b = null;
    }

    public static fcb a(mc9 mc9Var) {
        return new fcb(mc9Var, false);
    }

    @Override
    public final void C(long j, int i, wa8 wa8Var) {
        ArrayList arrayList;
        int i2 = 0;
        mc9 mc9Var = this.a;
        if (mc9Var != null) {
            if (mc9Var.getParent() instanceof oi3) {
                oi3 oi3Var = (oi3) mc9Var.getParent();
                if (oi3Var.k(j)) {
                    oi3Var.c0.add(wa8Var);
                    return;
                } else {
                    wa8Var.run();
                    return;
                }
            } else if (mc9Var.getParent() instanceof k9a) {
                k9a k9aVar = (k9a) mc9Var.getParent();
                mg4 mg4Var = k9aVar.y;
                g9a g9aVar = k9aVar.x;
                if (g9aVar != null && (arrayList = g9aVar.c) != null && mg4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            d9a d9aVar = (d9a) arrayList.get(i2);
                            if (d9aVar != null) {
                                TL_stories.StoryReaction storyReaction = d9aVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && vh3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    if (i2 >= 0) {
                        int K0 = mg4Var.K0();
                        int M0 = mg4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            mg4Var.g1(i2, pl.M(60.0f));
                            mc9Var.post(wa8Var);
                            return;
                        }
                    }
                }
                wa8Var.run();
                return;
            }
        }
        if (this.d) {
            xbb O1 = ah7.s1(ygc.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            es7.f(O1.a).k(es7.y5, new Object[0]);
        }
        wa8Var.run();
    }

    public final void b(eib eibVar) {
        View view = eibVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof dcb) {
            int[] iArr = this.c;
            ((dcb) view).b(iArr);
            eibVar.h = iArr[0];
            eibVar.i = iArr[1] - this.s;
        } else if (view instanceof qm0) {
            eibVar.h = ((qm0) view).f3;
            eibVar.i = (view.getMeasuredHeight() - eibVar.g.getPaddingBottom()) - this.s;
        } else {
            eibVar.h = view.getPaddingTop();
            eibVar.i = (eibVar.g.getMeasuredHeight() - eibVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void j(boolean z) {
        ecb ecbVar = this.e;
        if (ecbVar != null) {
            ecbVar.j(z);
        }
    }

    @Override
    public final boolean m(long j, int i, int i2, int i3, eib eibVar) {
        oi3 oi3Var;
        ViewGroup viewGroup;
        boolean z;
        bib bibVar = null;
        eibVar.a = null;
        eibVar.b = null;
        eibVar.c = null;
        eibVar.e = null;
        mc9 mc9Var = this.a;
        if (mc9Var != null && (mc9Var.getParent() instanceof oi3)) {
            oi3Var = (oi3) mc9Var.getParent();
        } else {
            oi3Var = null;
        }
        if (oi3Var != null && !oi3Var.g()) {
            viewGroup = oi3Var.r;
        } else {
            viewGroup = mc9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof ni3) {
                    ni3 ni3Var = (ni3) childAt;
                    if (ni3Var.F == j) {
                        eibVar.a = childAt;
                        eibVar.b = ni3Var.r;
                        eibVar.m = ni3Var.P;
                        eibVar.d = ni3Var.S;
                        oi3 oi3Var2 = (oi3) ni3Var.getParent().getParent();
                        eibVar.g = oi3Var2;
                        eibVar.i = 0.0f;
                        eibVar.h = 0.0f;
                        eibVar.k = 1.0f;
                        if (ni3Var.H && oi3Var2.g()) {
                            eibVar.f = new xoa(new Path(), (byte) 17);
                            return true;
                        }
                        eibVar.f = bibVar;
                        return true;
                    }
                } else if (childAt instanceof nh3) {
                    nh3 nh3Var = (nh3) childAt;
                    ImageReceiver imageReceiver = nh3Var.Z1;
                    fh3 fh3Var = nh3Var.v0;
                    int i5 = (nh3Var.getDialogId() > j ? 1 : (nh3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && nh3Var.X())) {
                        eibVar.a = childAt;
                        eibVar.m = fh3Var;
                        eibVar.b = imageReceiver;
                        eibVar.g = (View) nh3Var.getParent();
                        if (z2) {
                            eibVar.l = imageReceiver;
                            boolean z3 = fh3Var.w;
                        }
                        eibVar.k = 1.0f;
                        b(eibVar);
                        return true;
                    }
                } else if (childAt instanceof md2) {
                    md2 md2Var = (md2) childAt;
                    if (md2Var.getMessageObject().f1() == i) {
                        eibVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            eibVar.c = md2Var.W7;
                        } else {
                            eibVar.c = md2Var.getPhotoImage();
                        }
                        eibVar.g = (View) md2Var.getParent();
                        eibVar.k = 1.0f;
                        b(eibVar);
                        return true;
                    }
                } else if (childAt instanceof fm1) {
                    fm1 fm1Var = (fm1) childAt;
                    if (fm1Var.getMessageObject().f1() == i) {
                        eibVar.a = childAt;
                        if (fm1Var.getMessageObject().k.media.storyItem.noforwards) {
                            eibVar.b = fm1Var.getPhotoImage();
                        } else {
                            eibVar.c = fm1Var.getPhotoImage();
                        }
                        eibVar.g = (View) fm1Var.getParent();
                        eibVar.k = 1.0f;
                        b(eibVar);
                        return true;
                    }
                } else if ((childAt instanceof yoa) && mc9Var != null) {
                    yoa yoaVar = (yoa) childAt;
                    u87 messageObject = yoaVar.getMessageObject();
                    if ((yoaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.x4() && messageObject.f1() == i2 && messageObject.l.dialogId == j)) {
                        tb9 fastScroll = mc9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        eibVar.a = childAt;
                        eibVar.c = yoaVar.c;
                        eibVar.e = new o98(yoaVar, fastScroll, iArr, (byte) 15);
                        eibVar.g = (View) yoaVar.getParent();
                        eibVar.k = 1.0f;
                        b(eibVar);
                        return true;
                    }
                } else if (childAt instanceof vgc) {
                    vgc vgcVar = (vgc) childAt;
                    if (vgcVar.getDialogId() == j) {
                        kc0 kc0Var = vgcVar.a;
                        eibVar.a = kc0Var;
                        eibVar.m = vgcVar.U;
                        eibVar.b = kc0Var.getImageReceiver();
                        eibVar.g = (View) vgcVar.getParent();
                        eibVar.k = 1.0f;
                        b(eibVar);
                        return true;
                    }
                } else if (childAt instanceof n89) {
                    n89 n89Var = (n89) childAt;
                    bf0 bf0Var = n89Var.h;
                    if (n89Var.E != j) {
                        continue;
                    } else {
                        if (bf0Var != null && bf0Var.getImageReceiver() != null && bf0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (n89Var.n == i2 && z) {
                            eibVar.a = bf0Var;
                            eibVar.c = bf0Var.getImageReceiver();
                            eibVar.g = (View) n89Var.getParent();
                            float alphaInternal = n89Var.getAlphaInternal() * n89Var.getAlpha();
                            eibVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                eibVar.j = paint;
                                paint.setColor(wtb.v0(wtb.h5, n89Var.getResourcesProvider()));
                            }
                            b(eibVar);
                            return true;
                        } else if (!z) {
                            m89 m89Var = n89Var.c;
                            eibVar.a = m89Var;
                            eibVar.m = n89Var.F;
                            eibVar.b = m89Var.getImageReceiver();
                            eibVar.g = (View) n89Var.getParent();
                            float alphaInternal2 = n89Var.getAlphaInternal() * n89Var.getAlpha();
                            eibVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                eibVar.j = paint2;
                                paint2.setColor(wtb.v0(wtb.h5, n89Var.getResourcesProvider()));
                            }
                            b(eibVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof m09) {
                    m09 m09Var = (m09) childAt;
                    if (m09Var.getDialogId() == j) {
                        eibVar.a = m09Var;
                        eibVar.m = m09Var.w0;
                        eibVar.b = m09Var.r;
                        eibVar.g = (View) m09Var.getParent();
                        eibVar.k = 1.0f;
                        b(eibVar);
                        return true;
                    }
                } else if (childAt instanceof s7b) {
                    s7b s7bVar = (s7b) childAt;
                    if (s7bVar.getPostInfo().b() == i2) {
                        eibVar.a = s7bVar.getImageView();
                        eibVar.m = s7bVar.getStoryAvatarParams();
                        eibVar.c = s7bVar.getImageView().getImageReceiver();
                        eibVar.g = (View) s7bVar.getParent();
                        eibVar.k = 1.0f;
                        b(eibVar);
                        return true;
                    }
                } else if (childAt instanceof mn6) {
                    mn6 mn6Var = (mn6) childAt;
                    if (mn6Var.getStoryItem() != null && mn6Var.getStoryItem().dialogId == j && mn6Var.getStoryItem().messageId == i) {
                        eibVar.a = mn6Var.getAvatarImageView();
                        eibVar.m = mn6Var.getStoryAvatarParams();
                        eibVar.b = mn6Var.getAvatarImageView().getImageReceiver();
                        eibVar.g = (View) mn6Var.getParent();
                        eibVar.k = 1.0f;
                        b(eibVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                bibVar = null;
            }
        }
        return false;
    }

    public fcb(ww8 ww8Var) {
        this.c = new int[2];
        this.b = ww8Var;
        this.a = null;
    }
}
