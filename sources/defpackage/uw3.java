package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class uw3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public uw3(rwb rwbVar) {
        this.a = (byte) 1;
        this.c = rwbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        hi6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((rwb) this.c).k0 != null && ((String) this.b) != null && !ym9.d0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        ab7 ab7Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((xw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                rwb rwbVar = (rwb) obj;
                cub cubVar = rwbVar.m0;
                if (rwbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (rwbVar.w() && rwbVar.a()) {
                            if (!rwbVar.B()) {
                                CharSequence q = rwbVar.q();
                                if (q != null) {
                                    bm.g(q);
                                }
                            }
                            rwbVar.t();
                            rwbVar.e(true);
                            lbf lbfVar = rwbVar.D;
                            if (lbfVar != null) {
                                lbfVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!rwbVar.I() && (r = rwbVar.r(rwbVar.W, false)) != null) {
                            rwbVar.u = 0;
                            rwbVar.v = r.length();
                            rwbVar.t();
                            rwbVar.v();
                            bm.r(cubVar);
                            bm.f3(cubVar);
                        }
                    } else if (itemId == 3) {
                        if (rwbVar.k0 != null) {
                            String language = hi6.D0().y.getLanguage();
                            wt wtVar = rwbVar.k0;
                            CharSequence q2 = rwbVar.q();
                            cub cubVar2 = new cub(this, (byte) 4);
                            o oVar = wtVar.a;
                            xdc.M0(oVar.M, oVar.N, (String) this.b, language, q2, null, cubVar2);
                        }
                        rwbVar.t();
                    } else if (itemId == 2131296504) {
                        if (rwbVar.w()) {
                            mwb mwbVar = rwbVar.W;
                            if (mwbVar instanceof yd2) {
                                ab7Var = ((yd2) mwbVar).getMessageObject();
                            } else {
                                ab7Var = null;
                            }
                            if (ab7Var != null && rwbVar.q() != null) {
                                rwbVar.H(rwbVar.u, rwbVar.v, ab7Var);
                                rwbVar.e(true);
                            }
                        }
                        rwbVar.t();
                    } else if (itemId == 16908320) {
                        rwbVar.C();
                        rwbVar.t();
                    } else if (itemId == 16908322) {
                        rwbVar.G();
                        rwbVar.t();
                    } else {
                        rwbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((xw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, hi6.M0(2131746082, null));
                menu.add(0, 3, 2, hi6.M0(2131743514, null));
                menu.add(0, 16908320, 3, 17039363);
                menu.add(0, 16908322, 4, 17039371);
                menu.add(0, 16908319, 5, 17039373);
                return true;
        }
    }

    @Override
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((xw3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        rwb rwbVar;
        mwb mwbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((rwb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((rwb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (mwbVar = (rwbVar = (rwb) this.c).W) != null) {
                    CharSequence r = rwbVar.r(mwbVar, false);
                    if (!((rwb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((rwb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        rwb rwbVar2 = (rwb) this.c;
                        if (!rwbVar2.Z && (rwbVar2.u > 0 || rwbVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((rwb) this.c) instanceof xq9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    rwb rwbVar3 = (rwb) this.c;
                    if (rwbVar3 instanceof xq9) {
                        try {
                            qwb qwbVar = rwbVar3.C;
                            if (qwbVar != null) {
                                context = qwbVar.getContext();
                            } else {
                                context = a.b;
                            }
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                rwb rwbVar4 = (rwb) this.c;
                if (rwbVar4.k0 != null && rwbVar4.q() != null) {
                    a3f.b(((rwb) this.c).q().toString(), new dwb(this, menu), new dwb(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public uw3(xw3 xw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = xw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
