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
            if (mc9Var.getParent() instanceof ni3) {
                ni3 ni3Var = (ni3) mc9Var.getParent();
                if (ni3Var.k(j)) {
                    ni3Var.c0.add(wa8Var);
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
                                    if (tL_storyReactionPublicRepost.story != null && uh3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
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
                            mg4Var.g1(i2, ol.M(60.0f));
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
            xbb O1 = zg7.s1(ygc.t0).O1();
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
        } else if (view instanceof pm0) {
            eibVar.h = ((pm0) view).f3;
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
        ni3 ni3Var;
        ViewGroup viewGroup;
        boolean z;
        bib bibVar = null;
        eibVar.a = null;
        eibVar.b = null;
        eibVar.c = null;
        eibVar.e = null;
        mc9 mc9Var = this.a;
        if (mc9Var != null && (mc9Var.getParent() instanceof ni3)) {
            ni3Var = (ni3) mc9Var.getParent();
        } else {
            ni3Var = null;
        }
        if (ni3Var != null && !ni3Var.g()) {
            viewGroup = ni3Var.r;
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
                if (childAt instanceof mi3) {
                    mi3 mi3Var = (mi3) childAt;
                    if (mi3Var.F == j) {
                        eibVar.a = childAt;
                        eibVar.b = mi3Var.r;
                        eibVar.m = mi3Var.P;
                        eibVar.d = mi3Var.S;
                        ni3 ni3Var2 = (ni3) mi3Var.getParent().getParent();
                        eibVar.g = ni3Var2;
                        eibVar.i = 0.0f;
                        eibVar.h = 0.0f;
                        eibVar.k = 1.0f;
                        if (mi3Var.H && ni3Var2.g()) {
                            eibVar.f = new xoa(new Path(), (byte) 17);
                            return true;
                        }
                        eibVar.f = bibVar;
                        return true;
                    }
                } else if (childAt instanceof mh3) {
                    mh3 mh3Var = (mh3) childAt;
                    ImageReceiver imageReceiver = mh3Var.Z1;
                    eh3 eh3Var = mh3Var.v0;
                    int i5 = (mh3Var.getDialogId() > j ? 1 : (mh3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && mh3Var.X())) {
                        eibVar.a = childAt;
                        eibVar.m = eh3Var;
                        eibVar.b = imageReceiver;
                        eibVar.g = (View) mh3Var.getParent();
                        if (z2) {
                            eibVar.l = imageReceiver;
                            boolean z3 = eh3Var.w;
                        }
                        eibVar.k = 1.0f;
                        b(eibVar);
                        return true;
                    }
                } else if (childAt instanceof ld2) {
                    ld2 ld2Var = (ld2) childAt;
                    if (ld2Var.getMessageObject().e1() == i) {
                        eibVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            eibVar.c = ld2Var.W7;
                        } else {
                            eibVar.c = ld2Var.getPhotoImage();
                        }
                        eibVar.g = (View) ld2Var.getParent();
                        eibVar.k = 1.0f;
                        b(eibVar);
                        return true;
                    }
                } else if (childAt instanceof em1) {
                    em1 em1Var = (em1) childAt;
                    if (em1Var.getMessageObject().e1() == i) {
                        eibVar.a = childAt;
                        if (em1Var.getMessageObject().k.media.storyItem.noforwards) {
                            eibVar.b = em1Var.getPhotoImage();
                        } else {
                            eibVar.c = em1Var.getPhotoImage();
                        }
                        eibVar.g = (View) em1Var.getParent();
                        eibVar.k = 1.0f;
                        b(eibVar);
                        return true;
                    }
                } else if ((childAt instanceof yoa) && mc9Var != null) {
                    yoa yoaVar = (yoa) childAt;
                    t87 messageObject = yoaVar.getMessageObject();
                    if ((yoaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.w4() && messageObject.e1() == i2 && messageObject.l.dialogId == j)) {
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
                        jc0 jc0Var = vgcVar.a;
                        eibVar.a = jc0Var;
                        eibVar.m = vgcVar.U;
                        eibVar.b = jc0Var.getImageReceiver();
                        eibVar.g = (View) vgcVar.getParent();
                        eibVar.k = 1.0f;
                        b(eibVar);
                        return true;
                    }
                } else if (childAt instanceof n89) {
                    n89 n89Var = (n89) childAt;
                    af0 af0Var = n89Var.h;
                    if (n89Var.E != j) {
                        continue;
                    } else {
                        if (af0Var != null && af0Var.getImageReceiver() != null && af0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (n89Var.n == i2 && z) {
                            eibVar.a = af0Var;
                            eibVar.c = af0Var.getImageReceiver();
                            eibVar.g = (View) n89Var.getParent();
                            float alphaInternal = n89Var.getAlphaInternal() * n89Var.getAlpha();
                            eibVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                eibVar.j = paint;
                                paint.setColor(xtb.v0(xtb.h5, n89Var.getResourcesProvider()));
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
                                paint2.setColor(xtb.v0(xtb.h5, n89Var.getResourcesProvider()));
                            }
                            b(eibVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof l09) {
                    l09 l09Var = (l09) childAt;
                    if (l09Var.getDialogId() == j) {
                        eibVar.a = l09Var;
                        eibVar.m = l09Var.w0;
                        eibVar.b = l09Var.r;
                        eibVar.g = (View) l09Var.getParent();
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
                } else if (childAt instanceof ln6) {
                    ln6 ln6Var = (ln6) childAt;
                    if (ln6Var.getStoryItem() != null && ln6Var.getStoryItem().dialogId == j && ln6Var.getStoryItem().messageId == i) {
                        eibVar.a = ln6Var.getAvatarImageView();
                        eibVar.m = ln6Var.getStoryAvatarParams();
                        eibVar.b = ln6Var.getAvatarImageView().getImageReceiver();
                        eibVar.g = (View) ln6Var.getParent();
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
