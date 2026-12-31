package defpackage;
public final class r4b {
    public npc a;
    public z77 b;

    public final int a() {
        npc npcVar = this.a;
        if (npcVar instanceof opc) {
            return ((opc) npcVar).forwards;
        }
        if (npcVar instanceof ppc) {
            return ((ppc) npcVar).forwards;
        }
        return 0;
    }

    public final int b() {
        npc npcVar = this.a;
        if (npcVar instanceof opc) {
            return ((opc) npcVar).msg_id;
        }
        if (npcVar instanceof ppc) {
            return ((ppc) npcVar).story_id;
        }
        return 0;
    }

    public final int c() {
        npc npcVar = this.a;
        if (npcVar instanceof opc) {
            return ((opc) npcVar).reactions;
        }
        if (npcVar instanceof ppc) {
            return ((ppc) npcVar).reactions;
        }
        return 0;
    }

    public final int d() {
        npc npcVar = this.a;
        if (npcVar instanceof opc) {
            return ((opc) npcVar).views;
        }
        if (npcVar instanceof ppc) {
            return ((ppc) npcVar).views;
        }
        return 0;
    }
}
