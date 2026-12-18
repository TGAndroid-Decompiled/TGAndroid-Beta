package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class iz3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public iz3(w4c w4cVar) {
        this.a = (byte) 1;
        this.c = w4cVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        on6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((w4c) this.c).k0 != null && ((String) this.b) != null && !au9.j0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        ug7 ug7Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((lz3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                w4c w4cVar = (w4c) obj;
                stb stbVar = w4cVar.m0;
                if (w4cVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (w4cVar.w() && w4cVar.a()) {
                            if (!w4cVar.B()) {
                                CharSequence q = w4cVar.q();
                                if (q != null) {
                                    cm.g(q);
                                }
                            }
                            w4cVar.t();
                            w4cVar.e(true);
                            anf anfVar = w4cVar.D;
                            if (anfVar != null) {
                                anfVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!w4cVar.I() && (r = w4cVar.r(w4cVar.W, false)) != null) {
                            w4cVar.u = 0;
                            w4cVar.v = r.length();
                            w4cVar.t();
                            w4cVar.v();
                            cm.r(stbVar);
                            cm.f3(stbVar);
                        }
                    } else if (itemId == 3) {
                        if (w4cVar.k0 != null) {
                            String language = on6.D0().y.getLanguage();
                            yt ytVar = w4cVar.k0;
                            CharSequence q2 = w4cVar.q();
                            stb stbVar2 = new stb(this, (byte) 10);
                            o oVar = ytVar.a;
                            rmc.M0(oVar.P, oVar.Q, (String) this.b, language, q2, null, stbVar2);
                        }
                        w4cVar.t();
                    } else if (itemId == 2131296504) {
                        if (w4cVar.w()) {
                            r4c r4cVar = w4cVar.W;
                            if (r4cVar instanceof bf2) {
                                ug7Var = ((bf2) r4cVar).getMessageObject();
                            } else {
                                ug7Var = null;
                            }
                            if (ug7Var != null && w4cVar.q() != null) {
                                w4cVar.H(w4cVar.u, w4cVar.v, ug7Var);
                                w4cVar.e(true);
                            }
                        }
                        w4cVar.t();
                    } else if (itemId == 16908320) {
                        w4cVar.C();
                        w4cVar.t();
                    } else if (itemId == 16908322) {
                        w4cVar.G();
                        w4cVar.t();
                    } else {
                        w4cVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((lz3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, on6.M0(2131746046, null));
                menu.add(0, 3, 2, on6.M0(2131743478, null));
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
                ((lz3) this.c).F();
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
        w4c w4cVar;
        r4c r4cVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((w4c) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((w4c) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (r4cVar = (w4cVar = (w4c) this.c).W) != null) {
                    CharSequence r = w4cVar.r(r4cVar, false);
                    if (!((w4c) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((w4c) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        w4c w4cVar2 = (w4c) this.c;
                        if (!w4cVar2.Z && (w4cVar2.u > 0 || w4cVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((w4c) this.c) instanceof xx9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    w4c w4cVar3 = (w4c) this.c;
                    if (w4cVar3 instanceof xx9) {
                        try {
                            v4c v4cVar = w4cVar3.C;
                            if (v4cVar != null) {
                                context = v4cVar.getContext();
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
                w4c w4cVar4 = (w4c) this.c;
                if (w4cVar4.k0 != null && w4cVar4.q() != null) {
                    tdf.b(((w4c) this.c).q().toString(), new i4c(this, menu), new i4c(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public iz3(lz3 lz3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = lz3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
